'use client';

import { useState } from 'react';
import { PaymentMethod } from '@/types';
import {
  processPayment,
  validateCardDetails,
  formatCardNumber,
  formatExpiryDate,
} from '@/lib/payment-service';

interface PaymentFormProps {
  bookingId: number;
  amount: number;
  onSuccess: (transactionId: string) => void;
  onError: (error: string) => void;
}

export default function PaymentForm({
  bookingId,
  amount,
  onSuccess,
  onError,
}: PaymentFormProps) {
  const [paymentMethod, setPaymentMethod] = useState<PaymentMethod>(
    PaymentMethod.CREDIT_CARD
  );
  const [cardNumber, setCardNumber] = useState('');
  const [expiryDate, setExpiryDate] = useState('');
  const [cvv, setCvv] = useState('');
  const [cardHolderName, setCardHolderName] = useState('');
  const [processing, setProcessing] = useState(false);
  const [errors, setErrors] = useState<Record<string, string>>({});

  const validateForm = (): boolean => {
    const newErrors: Record<string, string> = {};

    if (paymentMethod === PaymentMethod.CREDIT_CARD) {
      if (!cardNumber || !validateCardDetails(cardNumber)) {
        newErrors.cardNumber = 'Invalid card number';
      }
      if (!expiryDate || !/^\d{2}\/\d{2}$/.test(expiryDate)) {
        newErrors.expiryDate = 'Invalid expiry date (MM/YY)';
      }
      if (!cvv || !/^\d{3,4}$/.test(cvv)) {
        newErrors.cvv = 'Invalid CVV';
      }
      if (!cardHolderName) {
        newErrors.cardHolderName = 'Cardholder name is required';
      }
    }

    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!validateForm()) {
      return;
    }

    setProcessing(true);

    try {
      const response = await processPayment({
        bookingId,
        amount,
        currency: 'USD',
        paymentMethod,
        cardDetails: {
          cardNumber: cardNumber.replace(/\s/g, ''),
          expiryDate,
          cvv,
          cardHolderName,
        },
      });

      if (response.status === 'COMPLETED') {
        onSuccess(response.transactionId);
      } else {
        onError(response.message || 'Payment processing failed');
      }
    } catch (error: any) {
      onError(error.message);
    } finally {
      setProcessing(false);
    }
  };

  return (
    <form onSubmit={handleSubmit} className="space-y-6">
      {/* Payment Method Selection */}
      <div>
        <label className="block text-sm font-medium text-foreground mb-3">
          Payment Method
        </label>
        <div className="space-y-2">
          {[
            PaymentMethod.CREDIT_CARD,
            PaymentMethod.DEBIT_CARD,
            PaymentMethod.BANK_TRANSFER,
          ].map((method) => (
            <label
              key={method}
              className="flex items-center gap-3 p-3 border border-border rounded cursor-pointer hover:border-accent transition"
            >
              <input
                type="radio"
                value={method}
                checked={paymentMethod === method}
                onChange={(e) => setPaymentMethod(e.target.value as any)}
                className="w-4 h-4"
              />
              <span className="text-foreground">{method.replace('_', ' ')}</span>
            </label>
          ))}
        </div>
      </div>

      {/* Credit/Debit Card Form */}
      {(paymentMethod === PaymentMethod.CREDIT_CARD ||
        paymentMethod === PaymentMethod.DEBIT_CARD) && (
        <>
          <div>
            <label className="block text-sm font-medium text-foreground mb-2">
              Cardholder Name
            </label>
            <input
              type="text"
              className="input"
              value={cardHolderName}
              onChange={(e) => setCardHolderName(e.target.value)}
              placeholder="John Doe"
            />
            {errors.cardHolderName && (
              <p className="text-error text-xs mt-1">{errors.cardHolderName}</p>
            )}
          </div>

          <div>
            <label className="block text-sm font-medium text-foreground mb-2">
              Card Number
            </label>
            <input
              type="text"
              className="input"
              value={formatCardNumber(cardNumber)}
              onChange={(e) =>
                setCardNumber(e.target.value.replace(/\s/g, ''))
              }
              placeholder="1234 5678 9012 3456"
              maxLength={19}
            />
            {errors.cardNumber && (
              <p className="text-error text-xs mt-1">{errors.cardNumber}</p>
            )}
          </div>

          <div className="grid grid-cols-2 gap-4">
            <div>
              <label className="block text-sm font-medium text-foreground mb-2">
                Expiry Date
              </label>
              <input
                type="text"
                className="input"
                value={expiryDate}
                onChange={(e) => setExpiryDate(formatExpiryDate(e.target.value))}
                placeholder="MM/YY"
                maxLength={5}
              />
              {errors.expiryDate && (
                <p className="text-error text-xs mt-1">{errors.expiryDate}</p>
              )}
            </div>
            <div>
              <label className="block text-sm font-medium text-foreground mb-2">
                CVV
              </label>
              <input
                type="text"
                className="input"
                value={cvv}
                onChange={(e) =>
                  setCvv(e.target.value.replace(/\D/g, '').slice(0, 4))
                }
                placeholder="123"
                maxLength={4}
              />
              {errors.cvv && (
                <p className="text-error text-xs mt-1">{errors.cvv}</p>
              )}
            </div>
          </div>
        </>
      )}

      {/* Bank Transfer Info */}
      {paymentMethod === PaymentMethod.BANK_TRANSFER && (
        <div className="p-4 bg-secondary rounded border border-border">
          <p className="text-foreground font-semibold mb-2">Bank Transfer Details</p>
          <p className="text-sm text-muted-foreground">
            You will receive bank transfer instructions via email. Please complete
            the transfer within 24 hours to confirm your booking.
          </p>
        </div>
      )}

      {/* Submit Button */}
      <button
        type="submit"
        disabled={processing}
        className="w-full btn-primary disabled:opacity-50 disabled:cursor-not-allowed"
      >
        {processing ? 'Processing Payment...' : `Pay $${amount.toFixed(2)}`}
      </button>

      <p className="text-xs text-muted-foreground text-center">
        Your payment information is secure and encrypted
      </p>
    </form>
  );
}
