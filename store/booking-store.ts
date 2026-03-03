import { create } from 'zustand';
import { Booking, Passenger, Flight, PaymentMethod } from '@/types';
import apiClient from '@/lib/api-client';

interface BookingStore {
  currentBooking: Partial<Booking> | null;
  passengers: Passenger[];
  selectedSeats: Map<string, string>;
  paymentMethod: PaymentMethod | null;
  loading: boolean;

  initializeBooking: (flight: Flight, numPassengers: number) => void;
  addPassenger: (passenger: Passenger) => void;
  updatePassenger: (index: number, passenger: Passenger) => void;
  selectSeat: (passengerIndex: number, seatNumber: string) => void;
  setPaymentMethod: (method: PaymentMethod) => void;
  createBooking: () => Promise<Booking>;
  clearBooking: () => void;
}

export const useBookingStore = create<BookingStore>((set, get) => ({
  currentBooking: null,
  passengers: [],
  selectedSeats: new Map(),
  paymentMethod: null,
  loading: false,

  initializeBooking: (flight: Flight, numPassengers: number) => {
    const passengers: Passenger[] = Array.from({ length: numPassengers }, () => ({
      firstName: '',
      lastName: '',
      email: '',
      phone: '',
      passengerType: 'ADULT',
    }));

    set({
      currentBooking: {
        flight,
        passengers,
        cabinClass: 'ECONOMY',
      },
      passengers,
      selectedSeats: new Map(),
    });
  },

  addPassenger: (passenger) => {
    const { passengers } = get();
    set({ passengers: [...passengers, passenger] });
  },

  updatePassenger: (index, passenger) => {
    const { passengers } = get();
    const updated = [...passengers];
    updated[index] = passenger;
    set({ passengers: updated });
  },

  selectSeat: (passengerIndex, seatNumber) => {
    const { selectedSeats } = get();
    const updated = new Map(selectedSeats);
    updated.set(`passenger_${passengerIndex}`, seatNumber);
    set({ selectedSeats: updated });
  },

  setPaymentMethod: (method) => set({ paymentMethod: method }),

  createBooking: async () => {
    set({ loading: true });
    try {
      const { currentBooking, passengers, selectedSeats, paymentMethod } = get();

      if (!currentBooking || !currentBooking.flight) {
        throw new Error('No flight selected');
      }

      const bookingData = {
        flightId: currentBooking.flight.id,
        passengers: passengers.map((p, idx) => ({
          ...p,
          seatNumber: selectedSeats.get(`passenger_${idx}`),
        })),
        cabinClass: currentBooking.cabinClass,
        paymentMethod,
      };

      const response = await apiClient.post('/bookings', bookingData);
      set({ loading: false });
      return response.data;
    } catch (error) {
      console.error('Booking creation failed:', error);
      set({ loading: false });
      throw error;
    }
  },

  clearBooking: () => {
    set({
      currentBooking: null,
      passengers: [],
      selectedSeats: new Map(),
      paymentMethod: null,
    });
  },
}));
