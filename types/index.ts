// Auth Types
export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  firstName: string;
  lastName: string;
  email: string;
  password: string;
  phone: string;
}

export interface AuthenticationResponse {
  token: string;
  message: string;
  refreshToken: string;
}

export interface UserRole {
  roleName: string;
}

export interface User {
  id: number;
  firstName: string;
  lastName: string;
  email: string;
  phone: string;
  createdAt: string;
  role: UserRole;
}

export interface AuthState {
  user: User | null;
  token: string | null;
  isAuthenticated: boolean;
}

// Flight Types
export interface Airport {
  id: number;
  code: string;
  name: string;
  city: string;
  country: string;
}

export interface Airline {
  id: number;
  code: string;
  name: string;
  logo?: string;
}

export interface Aircraft {
  id: number;
  model: string;
  manufacturer: string;
  totalSeats: number;
  economySeats: number;
  businessSeats: number;
}

export interface Flight {
  id: number;
  flightNumber: string;
  airline: Airline;
  aircraft: Aircraft;
  departureAirport: Airport;
  arrivalAirport: Airport;
  departureTime: string;
  arrivalTime: string;
  duration: number;
  economyPrice: number;
  businessPrice: number;
  availableEconomySeats: number;
  availableBusinessSeats: number;
  status: FlightStatus;
  createdAt: string;
  updatedAt: string;
}

export enum FlightStatus {
  SCHEDULED = 'SCHEDULED',
  BOARDING = 'BOARDING',
  DEPARTED = 'DEPARTED',
  IN_FLIGHT = 'IN_FLIGHT',
  LANDED = 'LANDED',
  DELAYED = 'DELAYED',
  CANCELLED = 'CANCELLED'
}

export interface FlightSearchParams {
  departureAirportId: number;
  arrivalAirportId: number;
  departureDate: string;
  returnDate?: string;
  passengers: number;
  cabinClass: 'ECONOMY' | 'BUSINESS';
}

// Booking Types
export interface Passenger {
  id?: number;
  firstName: string;
  lastName: string;
  email: string;
  phone: string;
  passengerType: PassengerType;
  seatNumber?: string;
}

export enum PassengerType {
  ADULT = 'ADULT',
  CHILD = 'CHILD',
  INFANT = 'INFANT'
}

export interface Ticket {
  id?: number;
  ticketNumber?: string;
  flight: Flight;
  passenger: Passenger;
  seatNumber?: string;
  cabinClass: string;
  status?: TicketStatus;
  createdAt?: string;
}

export enum TicketStatus {
  ISSUED = 'ISSUED',
  CANCELLED = 'CANCELLED',
  USED = 'USED'
}

export interface Booking {
  id?: number;
  bookingNumber?: string;
  user: User;
  flight: Flight;
  passengers: Passenger[];
  tickets: Ticket[];
  totalPrice: number;
  cabinClass: string;
  status?: BookingStatus;
  createdAt?: string;
  updatedAt?: string;
}

export enum BookingStatus {
  PENDING = 'PENDING',
  CONFIRMED = 'CONFIRMED',
  CANCELLED = 'CANCELLED',
  COMPLETED = 'COMPLETED'
}

// Payment Types
export interface Payment {
  id?: number;
  booking: Booking;
  amount: number;
  currency: string;
  paymentMethod: PaymentMethod;
  status?: PaymentStatus;
  transactionId?: string;
  createdAt?: string;
  updatedAt?: string;
}

export enum PaymentMethod {
  CREDIT_CARD = 'CREDIT_CARD',
  DEBIT_CARD = 'DEBIT_CARD',
  BANK_TRANSFER = 'BANK_TRANSFER',
  DIGITAL_WALLET = 'DIGITAL_WALLET'
}

export enum PaymentStatus {
  PENDING = 'PENDING',
  PROCESSING = 'PROCESSING',
  COMPLETED = 'COMPLETED',
  FAILED = 'FAILED',
  REFUNDED = 'REFUNDED'
}

// Seat Types
export interface Seat {
  number: string;
  row: number;
  column: string;
  cabinClass: 'ECONOMY' | 'BUSINESS';
  status: SeatStatus;
}

export enum SeatStatus {
  AVAILABLE = 'AVAILABLE',
  OCCUPIED = 'OCCUPIED',
  RESERVED = 'RESERVED',
  MAINTENANCE = 'MAINTENANCE'
}

// Search and Filter Types
export interface FlightFilter {
  minPrice?: number;
  maxPrice?: number;
  airline?: string;
  cabin?: 'ECONOMY' | 'BUSINESS';
  departureTime?: string;
}

export interface BookingFilters {
  status?: BookingStatus;
  startDate?: string;
  endDate?: string;
}
