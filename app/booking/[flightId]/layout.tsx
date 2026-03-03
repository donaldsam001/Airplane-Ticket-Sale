'use client';

import { useState } from 'react';

interface BookingLayoutProps {
  children: React.ReactNode;
  params: { flightId: string };
}

export default function BookingLayout({ children, params }: BookingLayoutProps) {
  const [step, setStep] = useState(1);

  return (
    <div className="min-h-screen bg-background">
      {/* Header */}
      <header className="border-b border-border bg-secondary sticky top-0 z-50">
        <div className="max-w-7xl mx-auto px-6 py-4">
          <div className="flex justify-between items-center mb-4">
            <div className="text-2xl font-bold text-accent">SkyBook</div>
            <div className="text-sm text-muted-foreground">Flight {params.flightId}</div>
          </div>

          {/* Progress Steps */}
          <div className="flex items-center justify-center gap-8">
            {[
              { step: 1, label: 'Passenger Details' },
              { step: 2, label: 'Seat Selection' },
              { step: 3, label: 'Review & Pay' },
            ].map((item, idx) => (
              <div key={item.step} className="flex items-center gap-4">
                <div
                  className={`w-8 h-8 rounded-full flex items-center justify-center font-semibold ${
                    step >= item.step
                      ? 'bg-accent text-accent-foreground'
                      : 'bg-border text-muted-foreground'
                  }`}
                >
                  {item.step}
                </div>
                <span className={step >= item.step ? 'text-foreground' : 'text-muted-foreground'}>
                  {item.label}
                </span>
                {idx < 2 && (
                  <div className={`h-1 w-12 ${step > item.step ? 'bg-accent' : 'bg-border'}`}></div>
                )}
              </div>
            ))}
          </div>
        </div>
      </header>

      {/* Content */}
      <main className="max-w-7xl mx-auto px-6 py-8">
        {children}
      </main>
    </div>
  );
}
