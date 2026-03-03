'use client';

import { Flight } from '@/types';
import { useBookingStore } from '@/store/booking-store';
import { useState } from 'react';

interface SeatSelectionProps {
  flight: Flight;
  onBack: () => void;
  onNext: () => void;
}

export default function SeatSelection({
  flight,
  onBack,
  onNext,
}: SeatSelectionProps) {
  const { passengers, selectedSeats, selectSeat } = useBookingStore();
  const [errors, setErrors] = useState<Record<number, string>>({});

  const ROWS = 10;
  const COLUMNS = ['A', 'B', 'C', 'D', 'E', 'F'];
  const BUSINESS_ROWS = 2;

  const generateSeats = (isBusiness: boolean) => {
    const seats = [];
    const startRow = isBusiness ? 1 : BUSINESS_ROWS + 1;
    const endRow = isBusiness ? BUSINESS_ROWS : ROWS;

    for (let row = startRow; row <= endRow; row++) {
      for (const col of COLUMNS) {
        seats.push({
          number: `${row}${col}`,
          row,
          col,
          isBusiness,
          isAvailable: Math.random() > 0.3, // Mock availability
        });
      }
    }
    return seats;
  };

  const businessSeats = generateSeats(true);
  const economySeats = generateSeats(false);
  const allSeats = [...businessSeats, ...economySeats];

  const handleSeatClick = (passengerIdx: number, seatNumber: string) => {
    selectSeat(passengerIdx, seatNumber);
  };

  const validateSeats = (): boolean => {
    const newErrors: Record<number, string> = {};
    let isValid = true;

    passengers.forEach((_, idx) => {
      if (!selectedSeats.has(`passenger_${idx}`)) {
        newErrors[idx] = `Please select a seat for passenger ${idx + 1}`;
        isValid = false;
      }
    });

    setErrors(newErrors);
    return isValid;
  };

  const handleNext = () => {
    if (validateSeats()) {
      onNext();
    }
  };

  return (
    <div className="card">
      <div className="mb-8">
        <h2 className="text-2xl font-bold text-foreground mb-2">Select Seats</h2>
        <p className="text-muted-foreground">Choose seats for each passenger</p>
      </div>

      {/* Legend */}
      <div className="flex gap-8 mb-8 p-4 bg-secondary rounded-lg">
        <div className="flex items-center gap-2">
          <div className="w-4 h-4 bg-accent rounded"></div>
          <span className="text-sm text-foreground">Available</span>
        </div>
        <div className="flex items-center gap-2">
          <div className="w-4 h-4 bg-primary rounded"></div>
          <span className="text-sm text-foreground">Selected</span>
        </div>
        <div className="flex items-center gap-2">
          <div className="w-4 h-4 bg-muted rounded"></div>
          <span className="text-sm text-foreground">Occupied</span>
        </div>
      </div>

      {/* Seat Map */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-12 mb-8">
        {/* Business Class */}
        <div>
          <h3 className="text-lg font-semibold text-foreground mb-4">Business Class</h3>
          <div className="p-6 border border-border rounded-lg">
            <div className="grid gap-2 mb-4" style={{ gridTemplateColumns: `repeat(6, 1fr)` }}>
              {businessSeats.map((seat) => {
                const isSelected = Array.from(selectedSeats.values()).includes(seat.number);
                return (
                  <button
                    key={seat.number}
                    onClick={() => {
                      const passengerIdx = passengers.findIndex(
                        (_, idx) => selectedSeats.get(`passenger_${idx}`) === seat.number
                      );
                      if (passengerIdx === -1) {
                        const availableIdx = passengers.findIndex(
                          (_, idx) => !selectedSeats.has(`passenger_${idx}`)
                        );
                        if (availableIdx !== -1 && seat.isAvailable) {
                          handleSeatClick(availableIdx, seat.number);
                        }
                      }
                    }}
                    disabled={!seat.isAvailable && !isSelected}
                    className={`p-2 rounded text-sm font-medium transition ${
                      isSelected
                        ? 'bg-primary text-primary-foreground'
                        : seat.isAvailable
                        ? 'bg-accent text-accent-foreground hover:opacity-80'
                        : 'bg-muted text-muted-foreground cursor-not-allowed'
                    }`}
                  >
                    {seat.number}
                  </button>
                );
              })}
            </div>
          </div>
        </div>

        {/* Economy Class */}
        <div>
          <h3 className="text-lg font-semibold text-foreground mb-4">Economy Class</h3>
          <div className="p-6 border border-border rounded-lg">
            <div className="grid gap-2" style={{ gridTemplateColumns: `repeat(6, 1fr)` }}>
              {economySeats.map((seat) => {
                const isSelected = Array.from(selectedSeats.values()).includes(seat.number);
                return (
                  <button
                    key={seat.number}
                    onClick={() => {
                      const passengerIdx = passengers.findIndex(
                        (_, idx) => selectedSeats.get(`passenger_${idx}`) === seat.number
                      );
                      if (passengerIdx === -1) {
                        const availableIdx = passengers.findIndex(
                          (_, idx) => !selectedSeats.has(`passenger_${idx}`)
                        );
                        if (availableIdx !== -1 && seat.isAvailable) {
                          handleSeatClick(availableIdx, seat.number);
                        }
                      }
                    }}
                    disabled={!seat.isAvailable && !isSelected}
                    className={`p-2 rounded text-sm font-medium transition ${
                      isSelected
                        ? 'bg-primary text-primary-foreground'
                        : seat.isAvailable
                        ? 'bg-accent text-accent-foreground hover:opacity-80'
                        : 'bg-muted text-muted-foreground cursor-not-allowed'
                    }`}
                  >
                    {seat.number}
                  </button>
                );
              })}
            </div>
          </div>
        </div>
      </div>

      {/* Passenger Seat Summary */}
      <div className="mb-8 p-4 bg-secondary rounded-lg">
        <h3 className="font-semibold text-foreground mb-3">Selected Seats</h3>
        <div className="space-y-2">
          {passengers.map((passenger, idx) => {
            const selectedSeat = selectedSeats.get(`passenger_${idx}`);
            return (
              <div key={idx} className="flex justify-between items-center">
                <span className="text-foreground">
                  {passenger.firstName} {passenger.lastName}
                </span>
                <span className={selectedSeat ? 'text-accent font-semibold' : 'text-error'}>
                  {selectedSeat || 'Not selected'}
                </span>
              </div>
            );
          })}
        </div>
      </div>

      {/* Navigation */}
      <div className="flex justify-between">
        <button onClick={onBack} className="btn-secondary">
          Back
        </button>
        <button onClick={handleNext} className="btn-primary">
          Continue to Payment
        </button>
      </div>
    </div>
  );
}
