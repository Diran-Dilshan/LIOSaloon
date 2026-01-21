# Admin Dashboard - Quick Start Guide

## Accessing the Admin Panel

### Main Dashboard
**URL:** `http://localhost:8080/admin/dashboard`

The main dashboard displays:
- 📊 Quick statistics (Pending, Confirmed, Completed bookings)
- 📅 Recent bookings table
- ⚡ Quick action cards for main functions

---

## Navigation Guide

### Sidebar Menu Structure

#### 📊 Dashboard
- Main admin overview page
- Key metrics and recent activity

#### 📋 Bookings Section
1. **All Bookings** - View and manage every booking
   - Filter by status
   - Edit, Approve, or Delete bookings
   - View customer details

2. **Service Bookings** - Hair & Beauty services only
   - Specialized service management
   - Stylist assignment
   - Service type filtering

3. **Product Bookings** - Product orders and purchases
   - Product management
   - Order quantity tracking
   - Category filtering

#### 💳 Payments Section
1. **All Payments** - Unified payment view
   - All payment types combined
   - Total payment tracking
   - Quick overview of all transactions

2. **Card Payments** - Credit & Debit card payments
   - Card type identification
   - Bank information
   - Secure card number display (masked)
   - Retry failed payments

3. **Bank Payments** - Bank transfer payments
   - Bank identification
   - Account verification
   - Transaction reference tracking
   - Approve/Confirm pending payments

#### 👥 Users
- Complete customer management
- User statistics
- Account status
- Membership tier management
- View/Block/Remove users

---

## Key Features by Page

### Dashboard Page
- **Stats Cards**: Colored indicators for different booking statuses
- **Recent Bookings**: Last 5 bookings displayed
- **Quick Actions**: Direct access to main sections

### Bookings Management
- **Filter Options**:
  - Status (All, Confirmed, Pending, Completed, Cancelled)
  - Date range
- **Actions**:
  - Edit - Modify booking details
  - Approve - Change status to confirmed
  - Delete - Remove booking

### Service Bookings
- **Stats Display**:
  - Total Services
  - Confirmed Today
  - Pending Review
  - Completed
- **Filters**:
  - Service Type (Hair Cut, Coloring, Spa, Massage)
  - Status

### Product Bookings
- **Order Tracking**:
  - Order ID
  - Customer name
  - Product details
  - Pricing
  - Order status
- **Categories**:
  - Shampoo
  - Conditioner
  - Serum
  - Treatments

### Payment Management (All Payments)
- **Payment Stats**:
  - Total Payments
  - Card Payments Amount
  - Bank Payments Amount
  - Pending Payments
- **Tab Navigation**:
  - All Payments
  - Card Payments Only
  - Bank Payments Only
- **Sample Payments Shown**:
  - Card: Ahmed Hassan - 💳 Card - Rs. 5,500 - Completed
  - Bank: Fatima Ali - 🏦 Bank - Rs. 3,200 - Completed
  - Pending: Sara Khan - 💳 Card - Rs. 2,800 - Pending (can retry)

### Card Payments
- **Card Types**:
  - Credit Card
  - Debit Card
- **Banks Supported**:
  - HBL (Habib Bank Limited)
  - UBL (United Bank Limited)
  - MCB Bank
  - Bank of Lodhran (BOL)
- **Actions**:
  - View transaction details
  - Retry failed payments
- **Display Format**:
  - **** **** **** XXXX (last 4 digits shown)

### Bank Payments
- **Banks Available**:
  - HBL
  - UBL
  - MCB
  - BOL
  - Al-Falah Bank
- **Statuses**:
  - Completed ✓
  - Processing ⏳
  - Pending ⏳
- **Actions**:
  - View details
  - Confirm/Approve pending transfers
- **Info Tracked**:
  - Account number (masked)
  - Reference number
  - Transaction date

### User Management
- **User Statistics**:
  - Total Users
  - Active Users
  - Inactive Users
  - Premium Members
- **User Information**:
  - User avatar (first letter)
  - Name
  - Email
  - Phone number
  - Membership tier
  - Number of bookings
  - Account status
  - Join date
- **Membership Types**:
  - Regular (default)
  - Premium (enhanced member)
  - VIP (top tier)
- **Actions**:
  - View user details
  - Block user
  - Remove user account

---

## Color Coding

### Status Badges
- 🟦 **Confirmed** - Blue background
- 🟨 **Pending** - Orange background
- 🟩 **Completed** - Green background
- 🟥 **Cancelled/Failed** - Red background

### Payment Methods
- 💳 **Card** - Pink badge
- 🏦 **Bank** - Purple badge

### User Status
- 🟩 **Active** - Green
- 🟥 **Inactive** - Red

---

## Common Tasks

### Create a New Booking
1. Click "Add New Booking" button on Bookings page
2. Enter customer details (name, email, phone)
3. Select service and date/time
4. Submit

### Approve a Pending Booking
1. Go to **All Bookings**
2. Filter by "PENDING" status
3. Click "Approve" button
4. Booking status changes to CONFIRMED

### Manage Payments
1. **For Card Payments**: Go to 💰 **Card Payments**
   - View all card transactions
   - Identify failed payments
   - Retry failed transactions

2. **For Bank Payments**: Go to 🏦 **Bank Payments**
   - View transfer details
   - Confirm pending transfers
   - Track reference numbers

### Block a User
1. Go to 👥 **Manage Users**
2. Find the user
3. Click "Block" button
4. User account is restricted

---

## Tips & Best Practices

✅ **Do:**
- Check dashboard daily for pending bookings
- Separate card and bank payments for better tracking
- Update booking status regularly
- Monitor pending payments
- Keep user information updated
- Use filters to find specific records quickly

❌ **Don't:**
- Leave pending payments unreviewed
- Delete bookings without proper backup
- Block users without reason
- Mix payment processing
- Ignore pending approvals

---

## Support

If you encounter any issues:
1. Check the browser console for errors
2. Verify database connectivity
3. Ensure all required fields are filled
4. Clear browser cache if UI doesn't load properly
5. Check server logs for backend errors

---

**Version:** 1.0.0
**Last Updated:** January 2026
**Dashboard URL:** `/admin/dashboard`
