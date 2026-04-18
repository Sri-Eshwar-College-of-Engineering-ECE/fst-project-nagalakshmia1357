// ============================================================
// SHARED SIDEBAR + TOPBAR RENDERER
// ============================================================
function renderLayout(pageTitle, activeNav) {
    const user = auth.getUser() || {};
    const initials = (user.fullName || 'U').split(' ').map(n => n[0]).join('').toUpperCase();

    const navItems = [
        { id: 'dashboard',    icon: '📊', label: 'Dashboard',    href: 'dashboard.html' },
        { id: 'properties',   icon: '🏠', label: 'Properties',   href: 'properties.html' },
        { id: 'tenants',      icon: '👥', label: 'Tenants',      href: 'tenants.html' },
        { id: 'payments',     icon: '💳', label: 'Payments',     href: 'payments.html' },
        { id: 'maintenance',  icon: '🔧', label: 'Maintenance',  href: 'maintenance.html' },
        { id: 'analytics',    icon: '📈', label: 'Analytics',    href: 'analytics.html' },
        { id: 'agreements',   icon: '📄', label: 'Agreements',   href: 'agreements.html' },
    ];

    const navHtml = navItems.map(n => `
        <a href="${n.href}" class="nav-item ${activeNav === n.id ? 'active' : ''}">
            <span class="icon">${n.icon}</span>${n.label}
        </a>`).join('');

    document.body.innerHTML = `
    <div class="app-layout">
      <aside class="sidebar" id="sidebar">
        <div class="sidebar-logo">🏠 <span>Rent</span>Pro</div>
        <nav class="sidebar-nav">${navHtml}</nav>
        <div style="padding:16px 20px;border-top:1px solid #334155">
          <a class="nav-item" onclick="auth.logout()" style="cursor:pointer">
            <span class="icon">🚪</span>Logout
          </a>
        </div>
      </aside>
      <div class="main-content">
        <header class="topbar">
          <span class="topbar-title">${pageTitle}</span>
          <div class="topbar-user">
            <span>${user.fullName || ''}</span>
            <span class="badge badge-info" style="font-size:.7rem">${user.role || ''}</span>
            <div class="avatar">${initials}</div>
          </div>
        </header>
        <main class="page-content" id="page-content"></main>
      </div>
    </div>`;
}
