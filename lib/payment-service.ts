import apiClient from './api-client';
import { PaymentMethod } from '@/types';

export interface PaymentRequest {
  bookingId: number;
  amount: number;
  currency: string;
  paymentMethod: PaymentMethod;
  cardDetails?: {
    cardNumber: string;
    expiryDate: string;
    cvv: string;
    cardHolderName: string;
  };
}

export interface PaymentResponse {
  transactionId: string;
  status: 'COMPLETED' | 'FAILED' | 'PROCESSING';
  amount: number;
  currency: string;
  message: string;
}

export const processPayment = async (
  paymentRequest: PaymentRequest
): Promise<PaymentResponse> => {
  try {
    const response = await apiClient.post('/payments/process', paymentRequest);
    return response.data;
  } catch (error: any) {
    throw new Error(
      error.response?.data?.message || 'Payment processing failed'
    );
  }
};

export const validateCardDetails = (cardNumber: string): boolean => {
  // Simple Luhn algorithm validation
  const digits = cardNumber.replace(/\D/g, '');
  if (digits.length !== 16) return false;

  let sum = 0;
  let isEven = false;

  for (let i = digits.length - 1; i >= 0; i--) {
    let digit = parseInt(digits[i], 10);

    if (isEven) {
      digit *= 2;
      if (digit > 9) {
        digit -= 9;
      }
    }

    sum += digit;
    isEven = !isEven;
  }

  return sum % 10 === 0;
};

export const formatCardNumber = (value: string): string => {
  return value
    .replace(/\s/g, '')
    .replace(/(\d{4})/g, '$1 ')
    .trim();
};

export const formatExpiryDate = (value: string): string => {
  const numbers = value.replace(/\D/g, '');
  if (numbers.length >= 2) {
    return numbers.slice(0, 2) + '/' + numbers.slice(2, 4);
  }
  return numbers;
};
