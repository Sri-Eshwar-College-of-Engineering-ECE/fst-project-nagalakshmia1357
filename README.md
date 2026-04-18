# 🏠 RentPro - Rental Property Management System

Full Stack application with **Java Spring Boot + MySQL + HTML/CSS/JS**

---

## ✅ What's Already Done

- ✅ Java 17 installed
- ✅ Maven 3.9.6 installed  
- ✅ MySQL 8.0 installed
- ✅ Database created with 11 tables
- ✅ Backend compiled successfully
- ✅ All 45 Java files created

---

## 🚀 How to Run the Project

### Step 1 — Start MySQL (if stopped)

Press `Win + S` → type `services` → find **MySQL80** → Right-click → **Start**

### Step 2 — Start Backend Server

Open VS Code terminal and run:

```powershell
cd "C:\Users\Admin\Rental _Management\backend"
```
```powershell
C:\Maven\apache-maven-3.9.6\bin\mvn.cmd spring-boot:run
```

Wait for this line:
```
Started RentalManagementApplication in X seconds
```

### Step 3 — Open Frontend

Open a **new terminal** (`Ctrl + Shift + 5`) and run:

```powershell
cd "C:\Users\Admin\Rental _Management\frontend\pages"
```
```powershell
Invoke-Item login.html
```

---

## 📋 Features Implemented

### Core Modules
- ✅ User Authentication with JWT (Owner, Manager, Tenant roles)
- ✅ Property Management (CRUD operations)
- ✅ Tenant Management with credit scoring
- ✅ Rent Payment tracking with late fees
- ✅ Maintenance Request System

### Advanced Features
- ✅ AI-based Rent Prediction (weighted scoring model)
- ✅ Smart Analytics Dashboard (income, expenses, occupancy)
- ✅ Digital PDF Agreement Generator (iText7)
- ✅ Multi-channel Notifications (Email, SMS, WhatsApp ready)
- ✅ ROI Analyzer for property investments
- ✅ Tenant Credit/Risk Scoring (0-100 scale)
- ✅ Scheduled Rent Reminders (daily at 9 AM)

---

## 🗂️ Project Structure

```
Rental _Management/
├── backend/
│   ├── src/main/java/com/rental/
│   │   ├── entity/          (8 entities)
│   │   ├── repository/      (8 JPA repositories)
│   │   ├── service/         (10 services)
│   │   ├── controller/      (9 REST controllers)
│   │   ├── security/        (JWT filter, utils)
│   │   ├── config/          (Security, exception handler)
│   │   └── dto/             (Request/Response DTOs)
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
├── frontend/
│   ├── pages/               (8 HTML pages)
│   ├── css/styles.css
│   └── js/
│       ├── api.js           (API client + auth)
│       └── layout.js        (Sidebar + topbar)
├── database/
│   └── schema.sql           (11 tables)
└── start-backend.bat
```

---

## 🔧 Configuration

### Database Connection
File: `backend/src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/rental_management
spring.datasource.username=root
spring.datasource.password=root
```

### JWT Secret
```properties
app.jwt.secret=RentalManagement2024SecretKeyForJWTTokenGenerationAndValidationPurposeOnlyDoNotShare
```

### Email (Optional - for rent reminders)
```properties
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
```

---

## 📊 Database Schema

11 tables created:
- `users` - User accounts with roles
- `roles` - OWNER, MANAGER, TENANT
- `properties` - Property details
- `tenants` - Tenant information
- `leases` - Rental agreements
- `rent_payments` - Payment records
- `maintenance_requests` - Maintenance tracking
- `expenses` - Property expenses
- `notifications` - Multi-channel alerts
- `rent_predictions` - AI predictions
- `audit_log` - Activity tracking

---

## 🌐 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

### Properties
- `GET /api/properties` - Get all properties
- `POST /api/properties` - Add new property
- `PUT /api/properties/{id}/status` - Update status
- `DELETE /api/properties/{id}` - Delete property

### Payments
- `GET /api/payments/lease/{leaseId}` - Get payments by lease
- `POST /api/payments` - Record payment
- `GET /api/payments/overdue` - Get overdue payments

### Maintenance
- `GET /api/maintenance/property/{id}` - Get requests by property
- `POST /api/maintenance` - Submit new request
- `PUT /api/maintenance/{id}/status` - Update status

### Analytics
- `GET /api/analytics/dashboard/{ownerId}` - Dashboard summary
- `GET /api/analytics/roi/{propertyId}` - ROI analysis
- `GET /api/analytics/predict-rent/{propertyId}` - AI rent prediction
- `GET /api/analytics/credit-score/{tenantId}` - Tenant credit score

### Agreements
- `POST /api/agreements/generate/{leaseId}` - Generate PDF
- `GET /api/agreements/download/{leaseId}` - Download PDF

---

## 🎯 How to Use

1. **Register** as Property Owner
2. **Login** with your credentials
3. **Add Properties** from Properties page
4. **Register Tenants** from Tenants page
5. **Create Lease** from Agreements page
6. **Record Payments** from Payments page
7. **View Analytics** from Dashboard/Analytics pages

---

## ⚠️ Common Issues & Solutions

### Issue 1: "Communications link failure"
**Solution:** Start MySQL service
```
Win + S → services → MySQL80 → Start
```

### Issue 2: "Port 8080 already in use"
**Solution:** Kill existing process
```powershell
netstat -ano | findstr :8080
taskkill /PID <process_id> /F
```

### Issue 3: "Cannot access webpage" after logout
**Solution:** Already fixed - logout now uses relative paths

### Issue 4: JWT signing key error
**Solution:** Already fixed - using HS256 with proper key length

### Issue 5: Lombok getters/setters not working
**Solution:** Already fixed - all entities rewritten without Lombok

---

## 🔐 Default Credentials

After registration, use your own email/password.

Test account (if you created one):
- Email: `test@example.com`
- Password: `password123`
- Role: OWNER

---

## 📦 Dependencies Used

- Spring Boot 3.2.0
- Spring Security + JWT (HS256)
- Spring Data JPA + Hibernate
- MySQL Connector 8.1.0
- iText7 (PDF generation)
- JavaMail (Email notifications)
- Chart.js (Frontend charts)

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.2 |
| Database | MySQL 8.0 |
| Security | JWT, BCrypt |
| Frontend | HTML5, CSS3, Vanilla JavaScript |
| Charts | Chart.js |
| PDF | iText7 |

---

## 📝 Next Steps to Enhance

1. Add file upload for property images
2. Integrate Twilio for WhatsApp/SMS
3. Add expense OCR scanning
4. Implement property demand forecasting
5. Add tenant self-service portal
6. Create mobile-responsive design
7. Add real-time notifications with WebSocket

---

## 🐛 Debugging

View backend logs in Terminal 1 where `mvn spring-boot:run` is running.

Check browser console (F12) for frontend errors.

Test API directly:
```powershell
Invoke-RestMethod -Uri 'http://localhost:8080/api/properties' -Headers @{Authorization="Bearer YOUR_TOKEN"}
```

---

## 📞 Support

Backend runs on: `http://localhost:8080`
Frontend: Open `frontend/pages/login.html` in browser

MySQL: `localhost:3306`
Database: `rental_management`
