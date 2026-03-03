# SkyBook Flight Booking Frontend

A modern, responsive Next.js 15 frontend for the SkyBook flight ticket booking system with role-based dashboards, JWT authentication, and comprehensive booking management.

## Features

### User Features
- **Authentication**: Secure JWT-based login and registration with automatic token refresh
- **Flight Search**: Advanced search with filters for date, time, price, and cabin class
- **Booking Management**: Multi-step booking process with passenger details and seat selection
- **My Bookings**: View and manage all personal flight bookings with status tracking
- **Profile Management**: Update personal information and preferences

### Admin Features
- **User Management**: Complete user account management and role assignment
- **Flight Management**: Create, edit, and manage flight schedules
- **Booking Oversight**: Monitor all bookings with status filtering and details view
- **Analytics Dashboard**: Comprehensive analytics with revenue tracking, booking trends, and route analysis
- **Statistics**: Real-time dashboard with key metrics and performance indicators

### Technical Features
- **TypeScript**: Full type safety with comprehensive type definitions
- **State Management**: Zustand for efficient state management with persistence
- **API Integration**: Axios with automatic JWT token handling and refresh
- **Responsive Design**: TailwindCSS for mobile-first responsive design
- **Dark Theme**: Premium dark aesthetic with cyan accent colors
- **Protected Routes**: Middleware-based route protection with role checking

## Project Structure

```
/app
  /admin              # Admin dashboard routes
    /users           # User management
    /flights         # Flight management
    /bookings        # Booking management
    /analytics       # Analytics and reports
  /auth
    /login           # Login page
    /register        # Registration page
  /booking
    /[flightId]      # Multi-step booking flow
    /confirmation    # Booking confirmation
  /search            # Flight search page
  /my-bookings       # User bookings page
  /dashboard         # Customer dashboard
  layout.tsx         # Root layout

/components
  /search            # Flight search components
  /booking           # Booking flow components
  /payment           # Payment components

/store               # Zustand state stores
  /auth-store        # Authentication state
  /flight-store      # Flight search state
  /booking-store     # Booking state

/lib                 # Utility functions and services
  /api-client        # Axios configuration
  /payment-service   # Payment processing
  /utils             # Helper functions

/types               # TypeScript type definitions

/public              # Static assets
```

## Getting Started

### Prerequisites
- Node.js 18+ 
- npm or yarn
- Backend API running on `http://localhost:8080/api`

### Installation

1. **Install dependencies**
```bash
npm install
```

2. **Configure environment variables**
Create a `.env.local` file:
```env
NEXT_PUBLIC_API_URL=http://localhost:8080/api
```

3. **Run development server**
```bash
npm run dev
```

The application will be available at `http://localhost:3000`

### Build for Production
```bash
npm run build
npm start
```

## API Integration

The frontend connects to the Spring Boot backend with the following main endpoints:

### Authentication
- `POST /auth/login` - User login
- `POST /auth/register` - User registration
- `POST /auth/refresh` - Token refresh
- `GET /users/me` - Get current user

### Flights
- `GET /flights/search` - Search flights
- `GET /flights/:id` - Get flight details
- `GET /flights` - List all flights

### Bookings
- `POST /bookings` - Create booking
- `GET /bookings/:id` - Get booking details
- `GET /bookings/my-bookings` - Get user's bookings
- `GET /admin/bookings` - Get all bookings (admin)

### Payments
- `POST /payments/process` - Process payment
- `GET /payments/:id` - Get payment details

### Admin
- `GET /admin/stats` - Dashboard statistics
- `GET /admin/users` - List all users
- `GET /admin/bookings` - List all bookings
- `GET /admin/analytics` - Analytics data

## Authentication Flow

1. **Login/Register**: User credentials are sent to the backend
2. **Token Storage**: JWT tokens stored in httpOnly cookies
3. **Automatic Refresh**: Token refresh happens automatically when expired
4. **Protected Routes**: Middleware checks authentication before allowing access
5. **Logout**: Clear cookies and redirect to login

## State Management

### Auth Store
- Manages user authentication state
- Persists user data across sessions
- Handles login/register/logout operations
- Automatic authentication check on app load

### Flight Store
- Manages flight search results
- Caches search parameters
- Handles flight selection

### Booking Store
- Manages multi-step booking process
- Tracks passenger information
- Maintains seat selections
- Handles booking creation

## Payment Processing

The payment system supports:
- **Credit/Debit Cards**: Full card validation with Luhn algorithm
- **Bank Transfers**: Reference-based transfers with email confirmation
- **Digital Wallets**: Placeholder for future integration

Payment form includes:
- Card validation
- Expiry date formatting
- CVV verification
- Error handling

## Styling

The application uses a custom color scheme with design tokens:
- **Primary**: Blue (`#3b82f6`)
- **Accent**: Cyan (`#06b6d4`)
- **Background**: Slate 900 (`#0f172a`)
- **Secondary**: Slate 800 (`#1e293b`)

All colors are defined as CSS variables in `globals.css` and can be easily customized.

## Components

### Search Components
- `SearchFilters`: Flight search form with filters
- `FlightResultsList`: Display search results
- `FlightCard`: Individual flight display

### Booking Components
- `PassengerForm`: Multi-passenger form
- `SeatSelection`: Interactive seat map
- `BookingReview`: Booking summary and confirmation

### Admin Components
- User management table
- Booking status overview
- Analytics charts and graphs

## Performance Optimizations

- **Code Splitting**: Automatic route-based code splitting
- **Image Optimization**: Optimized image loading
- **Caching**: Zustand persistence for state caching
- **API Caching**: Automatic request deduplication
- **Tree Shaking**: Unused code elimination in production builds

## Security

- **HTTPS**: All API calls use secure connections
- **CORS**: Configured for backend communication
- **XSS Prevention**: React's built-in XSS protection
- **CSRF Protection**: Token-based CSRF prevention
- **Input Validation**: Client and server-side validation
- **Secure Cookies**: HttpOnly, Secure, SameSite flags

## Future Enhancements

- [ ] Email notifications for bookings
- [ ] SMS confirmation codes
- [ ] Mobile app (React Native)
- [ ] Real-time seat availability updates
- [ ] Advanced analytics with charts
- [ ] Multi-language support
- [ ] Dark/Light theme toggle
- [ ] Booking cancellation with refunds
- [ ] Customer support chat
- [ ] Social login (Google, GitHub)

## Troubleshooting

### API Connection Issues
- Check backend is running on correct port
- Verify `NEXT_PUBLIC_API_URL` environment variable
- Check browser console for CORS errors

### Authentication Problems
- Clear browser cookies
- Check token expiration in browser storage
- Verify backend JWT configuration

### Build Errors
- Clear `.next` folder: `rm -rf .next`
- Reinstall dependencies: `rm -rf node_modules && npm install`
- Check Node.js version (18+)

## Contributing

1. Create a feature branch
2. Make your changes
3. Submit a pull request
4. Ensure all tests pass

## License

Proprietary - All rights reserved
