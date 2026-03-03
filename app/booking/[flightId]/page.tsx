'use client';

import { useState, useEffect } from 'react';
import { useRouter, useParams } from 'next/navigation';
import { useBookingStore } from '@/store/booking-store';
import apiClient from '@/lib/api-client';
import PassengerForm from '@/components/booking/PassengerForm';
import SeatSelection from '@/components/booking/SeatSelection';
import BookingReview from '@/components/booking/BookingReview';
import { Flight } from '@/types';

export default function BookingPage() {
  const router = useRouter();
  const params = useParams();
  const flightId = parseInt(params.flightId as string);

  const [step, setStep] = useState(1);
  const [flight, setFlight] = useState<Flight | null>(null);
  const [numPassengers, setNumPassengers] = useState(1);
  const [loading, setLoading] = useState(true);

  const { currentBooking, initializeBooking } = useBookingStore();

  useEffect(() => {
    const fetchFlight = async () => {
      try {
        const response = await apiClient.get(`/flights/${flightId}`);
        setFlight(response.data);
      } catch (error) {
        console.error('Failed to fetch flight:', error);
        router.push('/search');
      } finally {
        setLoading(false);
      }
    };

    fetchFlight();
  }, [flightId, router]);

  useEffect(() => {
    if (flight && !currentBooking) {
      initializeBooking(flight, numPassengers);
    }
  }, [flight, currentBooking, numPassengers, initializeBooking]);

  if (loading) {
    return <div className="text-center py-12">Loading flight details...</div>;
  }

  if (!flight) {
    return <div className="text-center py-12">Flight not found</div>;
  }

  return (
    <div className="space-y-8">
      {/* Step 1: Passenger Details */}
      {step === 1 && (
        <PassengerForm
          flight={flight}
          onNumPassengersChange={setNumPassengers}
          onNext={() => setStep(2)}
        />
      )}

      {/* Step 2: Seat Selection */}
      {step === 2 && (
        <SeatSelection
          flight={flight}
          onBack={() => setStep(1)}
          onNext={() => setStep(3)}
        />
      )}

      {/* Step 3: Review & Pay */}
      {step === 3 && (
        <BookingReview
          flight={flight}
          onBack={() => setStep(2)}
        />
      )}
    </div>
  );
}
