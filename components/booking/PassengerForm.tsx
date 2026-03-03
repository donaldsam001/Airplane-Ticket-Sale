'use client';

import { useState, useEffect } from 'react';
import { Flight, Passenger, PassengerType } from '@/types';
import { useBookingStore } from '@/store/booking-store';
import { formatDate } from '@/lib/utils';

interface PassengerFormProps {
  flight: Flight;
  onNumPassengersChange: (num: number) => void;
  onNext: () => void;
}

export default function PassengerForm({
  flight,
  onNumPassengersChange,
  onNext,
}: PassengerFormProps) {
  const [numPassengers, setNumPassengers] = useState(1);
  const { passengers, updatePassenger, currentBooking } = useBookingStore();
  const [errors, setErrors] = useState<Record<number, string>>({});

  const handleNumPassengersChange = (num: number) => {
    setNumPassengers(num);
    onNumPassengersChange(num);
  };

  const handlePassengerChange = (
    index: number,
    field: keyof Passenger,
    value: any
  ) => {
    const updated = { ...passengers[index], [field]: value };
    updatePassenger(index, updated as Passenger);
  };

  const validatePassengers = (): boolean => {
    const newErrors: Record<number, string> = {};
    let isValid = true;

    passengers.forEach((passenger, idx) => {
      if (!passenger.firstName || !passenger.lastName || !passenger.email || !passenger.phone) {
        newErrors[idx] = 'All fields are required';
        isValid = false;
      }
    });

    setErrors(newErrors);
    return isValid;
  };

  const handleNext = () => {
    if (validatePassengers()) {
      onNext();
    }
  };

  return (
    <div className="card">
      <div className="mb-8">
        <h2 className="text-2xl font-bold text-foreground mb-2">Passenger Details</h2>
        <p className="text-muted-foreground">Enter information for all passengers</p>
      </div>

      {/* Flight Summary */}
      <div className="grid grid-cols-2 gap-4 mb-8 p-4 bg-secondary rounded-lg border border-border">
        <div>
          <p className="text-sm text-muted-foreground">Flight</p>
          <p className="font-semibold text-foreground">{flight.flightNumber}</p>
        </div>
        <div>
          <p className="text-sm text-muted-foreground">Date</p>
          <p className="font-semibold text-foreground">{formatDate(flight.departureTime)}</p>
        </div>
        <div>
          <p className="text-sm text-muted-foreground">Route</p>
          <p className="font-semibold text-foreground">
            {flight.departureAirport.code} → {flight.arrivalAirport.code}
          </p>
        </div>
        <div>
          <p className="text-sm text-muted-foreground">Airline</p>
          <p className="font-semibold text-foreground">{flight.airline.name}</p>
        </div>
      </div>

      {/* Number of Passengers */}
      <div className="mb-8">
        <label className="block text-sm font-medium text-foreground mb-3">
          Number of Passengers
        </label>
        <div className="flex gap-2">
          {[1, 2, 3, 4, 5, 6].map((num) => (
            <button
              key={num}
              onClick={() => handleNumPassengersChange(num)}
              className={`px-4 py-2 rounded-lg font-medium transition ${
                numPassengers === num
                  ? 'bg-accent text-accent-foreground'
                  : 'bg-border text-foreground hover:bg-border/80'
              }`}
            >
              {num}
            </button>
          ))}
        </div>
      </div>

      {/* Passenger Forms */}
      <div className="space-y-6 mb-8">
        {passengers.map((passenger, idx) => (
          <div key={idx} className="p-6 border border-border rounded-lg">
            <h3 className="text-lg font-semibold text-foreground mb-4">
              Passenger {idx + 1}
            </h3>

            {errors[idx] && (
              <div className="p-3 bg-error/10 border border-error text-error rounded-lg text-sm mb-4">
                {errors[idx]}
              </div>
            )}

            <div className="grid grid-cols-2 gap-4 mb-4">
              <div>
                <label className="block text-sm font-medium text-foreground mb-2">
                  First Name
                </label>
                <input
                  type="text"
                  className="input"
                  value={passenger.firstName}
                  onChange={(e) =>
                    handlePassengerChange(idx, 'firstName', e.target.value)
                  }
                  placeholder="John"
                />
              </div>
              <div>
                <label className="block text-sm font-medium text-foreground mb-2">
                  Last Name
                </label>
                <input
                  type="text"
                  className="input"
                  value={passenger.lastName}
                  onChange={(e) =>
                    handlePassengerChange(idx, 'lastName', e.target.value)
                  }
                  placeholder="Doe"
                />
              </div>
            </div>

            <div className="grid grid-cols-2 gap-4 mb-4">
              <div>
                <label className="block text-sm font-medium text-foreground mb-2">
                  Email
                </label>
                <input
                  type="email"
                  className="input"
                  value={passenger.email}
                  onChange={(e) => handlePassengerChange(idx, 'email', e.target.value)}
                  placeholder="john@example.com"
                />
              </div>
              <div>
                <label className="block text-sm font-medium text-foreground mb-2">
                  Phone
                </label>
                <input
                  type="tel"
                  className="input"
                  value={passenger.phone}
                  onChange={(e) => handlePassengerChange(idx, 'phone', e.target.value)}
                  placeholder="+1 (555) 000-0000"
                />
              </div>
            </div>

            <div>
              <label className="block text-sm font-medium text-foreground mb-2">
                Passenger Type
              </label>
              <select
                className="input"
                value={passenger.passengerType}
                onChange={(e) =>
                  handlePassengerChange(idx, 'passengerType', e.target.value)
                }
              >
                <option value={PassengerType.ADULT}>Adult</option>
                <option value={PassengerType.CHILD}>Child</option>
                <option value={PassengerType.INFANT}>Infant</option>
              </select>
            </div>
          </div>
        ))}
      </div>

      {/* Navigation */}
      <div className="flex justify-end">
        <button onClick={handleNext} className="btn-primary">
          Continue to Seat Selection
        </button>
      </div>
    </div>
  );
}
