'use client';

import { useState } from 'react';
import { useRouter } from 'next/navigation';
import { Flight, PaymentMethod } from '@/types';
import { useBookingStore } from '@/store/booking-store';
import { formatDate, formatTime, formatCurrency, formatDuration } from '@/lib/utils';

interface BookingReviewProps {
  flight: Flight;
  onBack: () => void;
}

export default function BookingReview({ flight, onBack }: BookingReviewProps) {
  const router = useRouter();
  const { passengers, selectedSeats, createBooking, loading } = useBookingStore();
  const [paymentMethod, setPaymentMethod] = useState<PaymentMethod>(
    PaymentMethod.CREDIT_CARD
  );
  const [error, setError] = useState('');

  const calculateTotal = () => {
    return passengers.length * flight.economyPrice;
  };

  const handleBooking = async () => {
    setError('');
    try {
      const booking = await createBooking();
      router.push(`/booking/confirmation/${booking.id}`);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Booking failed');
    }
  };

  const total = calculateTotal();

  return (
    <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
      {/* Details */}
      <div className="lg:col-span-2 space-y-6">
        {/* Flight Summary */}
        <div className="card">
          <h2 className="text-2xl font-bold text-foreground mb-6">Flight Details</h2>
          <div className="flex justify-between items-start mb-6 pb-6 border-b border-border">
            <div>
              <p className="text-muted-foreground text-sm">Departure</p>
              <p className="text-2xl font-bold text-foreground">
                {formatTime(flight.departureTime)}
              </p>
              <p className="text-foreground font-semibold mt-1">
                {flight.departureAirport.code}
              </p>
            </div>
            <div className="text-center">
              <p className="text-muted-foreground text-sm mb-2">
                {formatDuration(flight.duration)}
              </p>
              <div className="flex items-center gap-2">
                <div className="h-px flex-1 bg-border"></div>
                <span className="text-muted-foreground">✈</span>
                <div className="h-px flex-1 bg-border"></div>
              </div>
            </div>
            <div className="text-right">
              <p className="text-muted-foreground text-sm">Arrival</p>
              <p className="text-2xl font-bold text-foreground">
                {formatTime(flight.arrivalTime)}
              </p>
              <p className="text-foreground font-semibold mt-1">
                {flight.arrivalAirport.code}
              </p>
            </div>
          </div>

          <div className="grid grid-cols-2 gap-4">
            <div>
              <p className="text-muted-foreground text-sm">Flight Number</p>
              <p className="text-foreground font-semibold">{flight.flightNumber}</p>
            </div>
            <div>
              <p className="text-muted-foreground text-sm">Airline</p>
              <p className="text-foreground font-semibold">{flight.airline.name}</p>
            </div>
            <div>
              <p className="text-muted-foreground text-sm">Aircraft</p>
              <p className="text-foreground font-semibold">{flight.aircraft.model}</p>
            </div>
            <div>
              <p className="text-muted-foreground text-sm">Date</p>
              <p className="text-foreground font-semibold">{formatDate(flight.departureTime)}</p>
            </div>
          </div>
        </div>

        {/* Passengers */}
        <div className="card">
          <h2 className="text-2xl font-bold text-foreground mb-6">Passengers</h2>
          <div className="space-y-3">
            {passengers.map((passenger, idx) => (
              <div
                key={idx}
                className="flex justify-between items-center p-3 bg-secondary rounded border border-border"
              >
                <div>
                  <p className="text-foreground font-semibold">
                    {passenger.firstName} {passenger.lastName}
                  </p>
                  <p className="text-sm text-muted-foreground">{passenger.passengerType}</p>
                </div>
                <div className="text-right">
                  <p className="text-foreground font-semibold">
                    {selectedSeats.get(`passenger_${idx}`)}
                  </p>
                  <p className="text-sm text-muted-foreground">Seat</p>
                </div>
              </div>
            ))}
          </div>
        </div>

        {/* Payment Method */}
        <div className="card">
          <h2 className="text-2xl font-bold text-foreground mb-6">Payment Method</h2>
          <div className="space-y-3">
            {[PaymentMethod.CREDIT_CARD, PaymentMethod.DEBIT_CARD, PaymentMethod.BANK_TRANSFER].map(
              (method) => (
                <label key={method} className="flex items-center gap-3 p-3 border border-border rounded cursor-pointer hover:border-accent transition">
                  <input
                    type="radio"
                    value={method}
                    checked={paymentMethod === method}
                    onChange={(e) => setPaymentMethod(e.target.value as any)}
                    className="w-4 h-4"
                  />
                  <span className="text-foreground">{method.replace('_', ' ')}</span>
                </label>
              )
            )}
          </div>
        </div>
      </div>

      {/* Booking Summary Sidebar */}
      <div className="lg:col-span-1">
        <div className="card sticky top-24">
          <h3 className="text-xl font-bold text-foreground mb-6">Booking Summary</h3>

          <div className="space-y-3 mb-6 pb-6 border-b border-border">
            <div className="flex justify-between">
              <span className="text-muted-foreground">
                {passengers.length} Passenger{passengers.length !== 1 ? 's' : ''}
              </span>
              <span className="text-foreground font-semibold">
                {formatCurrency(flight.economyPrice * passengers.length)}
              </span>
            </div>
            <div className="flex justify-between">
              <span className="text-muted-foreground">Taxes & Fees</span>
              <span className="text-foreground font-semibold">
                {formatCurrency(flight.economyPrice * passengers.length * 0.1)}
              </span>
            </div>
          </div>

          <div className="flex justify-between mb-6 pb-6 border-b border-border">
            <span className="text-lg font-bold text-foreground">Total</span>
            <span className="text-lg font-bold text-accent">
              {formatCurrency(total + total * 0.1)}
            </span>
          </div>

          {error && (
            <div className="p-3 bg-error/10 border border-error text-error rounded-lg text-sm mb-4">
              {error}
            </div>
          )}

          <div className="space-y-3">
            <button
              onClick={handleBooking}
              disabled={loading}
              className="w-full btn-primary disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {loading ? 'Processing...' : 'Complete Booking'}
            </button>
            <button onClick={onBack} className="w-full btn-secondary">
              Back
            </button>
          </div>

          <p className="text-xs text-muted-foreground text-center mt-4">
            By completing this booking, you agree to our terms and conditions
          </p>
        </div>
      </div>
    </div>
  );
}
