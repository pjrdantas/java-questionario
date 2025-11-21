package com.questionario.design;

/**
 * Questão 3: Exemplo de padrão Adapter
 * Desacopla o sistema de uma biblioteca externa hipotética.
 */
public class ThirdPartyAdapterExample {

    // Interface usada pelo nosso sistema
    public interface PaymentProcessor {
        void pay(double amount);
    }

    // Biblioteca externa simulada (TORNAR PÚBLICA)
    public static class ExternalPayment {
        public void makePayment(double value) {
            System.out.println("Pagamento realizado: " + value);
        }
    }

    // Adapter (TORNAR PÚBLICO)
    public static class PaymentAdapter implements PaymentProcessor {
        private ExternalPayment externalPayment;

        public PaymentAdapter(ExternalPayment externalPayment) {
            this.externalPayment = externalPayment;
        }

        @Override
        public void pay(double amount) {
            externalPayment.makePayment(amount);
        }
    }

    // main interno opcional
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentAdapter(new ExternalPayment());
        processor.pay(100.0);
    }
}
