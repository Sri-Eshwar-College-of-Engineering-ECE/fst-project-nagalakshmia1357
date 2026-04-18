// ============================================================
// API CLIENT & AUTH UTILITIES
// ============================================================
const API_BASE = 'http://localhost:8080/api';

const api = {
    _headers() {
        const token = localStorage.getItem('token');
        return {
            'Content-Type': 'application/json',
            ...(token ? { 'Authorization': `Bearer ${token}` } : {})
        };
    },

    async get(path) {
        try {
            const res = await fetch(API_BASE + path, { headers: this._headers() });
            if (res.status === 401) { auth.logout(); return null; }
            if (!res.ok) {
                const err = await res.json().catch(() => ({ error: 'Request failed' }));
                throw new Error(err.error || 'Request failed');
            }
            return res.json();
        } catch (e) {
            if (e.message === 'Failed to fetch') throw new Error('Cannot connect to server. Make sure backend is running.');
            throw e;
        }
    },

    async post(path, body) {
        try {
            const res = await fetch(API_BASE + path, {
                method: 'POST', headers: this._headers(), body: JSON.stringify(body)
            });
            if (res.status === 401) { auth.logout(); return null; }
            if (!res.ok) {
                const err = await res.json().catch(() => ({ error: 'Request failed' }));
                throw new Error(err.error || 'Request failed');
            }
            return res.json();
        } catch (e) {
            if (e.message === 'Failed to fetch') throw new Error('Cannot connect to server. Make sure backend is running.');
            throw e;
        }
    },

    async put(path, body) {
        try {
            const res = await fetch(API_BASE + path, {
                method: 'PUT', headers: this._headers(), body: JSON.stringify(body)
            });
            if (!res.ok) {
                const err = await res.json().catch(() => ({ error: 'Request failed' }));
                throw new Error(err.error || 'Request failed');
            }
            return res.json();
        } catch (e) {
            if (e.message === 'Failed to fetch') throw new Error('Cannot connect to server. Make sure backend is running.');
            throw e;
        }
    },

    async delete(path) {
        try {
            const res = await fetch(API_BASE + path, { method: 'DELETE', headers: this._headers() });
            if (!res.ok) throw new Error('Delete failed');
            return true;
        } catch (e) {
            if (e.message === 'Failed to fetch') throw new Error('Cannot connect to server. Make sure backend is running.');
            throw e;
        }
    }
};

// ── Auth ──────────────────────────────────────────────────
const auth = {
    getUser()    { return JSON.parse(localStorage.getItem('user') || 'null'); },
    getToken()   { return localStorage.getItem('token'); },
    isLoggedIn() { return !!this.getToken(); },

    save(data) {
        localStorage.setItem('token', data.token);
        localStorage.setItem('user', JSON.stringify({
            id: data.userId, email: data.email, role: data.role, fullName: data.fullName
        }));
    },

    logout() {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        window.location.href = 'login.html';
    },

    requireAuth() {
        if (!this.isLoggedIn()) {
            localStorage.removeItem('token');
            localStorage.removeItem('user');
            window.location.href = 'login.html';
        }
    }
};

// ── UI Helpers ────────────────────────────────────────────
function showAlert(msg, type = 'success', containerId = 'alert-container') {
    const el = document.getElementById(containerId);
    if (!el) return;
    el.innerHTML = `<div class="alert alert-${type}">${msg}</div>`;
    setTimeout(() => { if (el) el.innerHTML = ''; }, 4000);
}

function openModal(id)  {
    const el = document.getElementById(id);
    if (el) el.style.display = 'flex';
}
function closeModal(id) {
    const el = document.getElementById(id);
    if (el) el.style.display = 'none';
}

function badgeHtml(status) {
    const map = {
        AVAILABLE: 'success', OCCUPIED: 'info', MAINTENANCE: 'warning', INACTIVE: 'muted',
        PAID: 'success', PENDING: 'warning', OVERDUE: 'danger', PARTIAL: 'info',
        OPEN: 'warning', IN_PROGRESS: 'info', RESOLVED: 'success', CANCELLED: 'muted',
        LOW: 'success', MEDIUM: 'warning', HIGH: 'danger', EMERGENCY: 'danger',
        ACTIVE: 'success', EXPIRED: 'muted', TERMINATED: 'danger'
    };
    return `<span class="badge badge-${map[status] || 'muted'}">${status || '—'}</span>`;
}

function formatCurrency(amount) {
    return '₹' + Number(amount || 0).toLocaleString('en-IN', { minimumFractionDigits: 2 });
}

function formatDate(dateStr) {
    if (!dateStr) return '—';
    return new Date(dateStr).toLocaleDateString('en-IN', { day: '2-digit', month: 'short', year: 'numeric' });
}

function showLoading(containerId = 'page-content') {
    const el = document.getElementById(containerId);
    if (el) el.innerHTML = `<div style="text-align:center;padding:60px;color:var(--muted)">
        <div style="font-size:2rem">⏳</div><div style="margin-top:12px">Loading...</div></div>`;
}

function showError(msg, containerId = 'page-content') {
    const el = document.getElementById(containerId);
    if (el) el.innerHTML = `<div class="alert alert-danger" style="margin:20px">
        ⚠️ ${msg}</div>`;
}
