public class PaymentHistory {
    public static void main(String[] args) {
        int[] payments = {250, 1200, 90, 500, 3000};
        for (int i = 0; i < payments.length; i++) {
            System.out.println("Payment: " + payments[i] + " Index: " + i);
        }
        System.out.println("Total of " + payments.length + " payments: " + totalOf(payments));
        System.out.println("Highest of " + payments.length + " payments: " + highestOf(payments));
        System.out.println("Total payments of 500 or more: " + countAtLeast(payments, 500));
        addFees(payments);
        for (int i = 0; i < payments.length; i++) {
            System.out.println("Updated payment after adding fee at index: " + i + " : " + payments[i]);
        }
        System.out.println("The new total after adding fees: " + totalOf(payments));
    }

    static int totalOf(int[] payments) {
        int sum = 0;
        for (int payment : payments) {
            sum += payment;
        }
        return sum;
    }

    static int highestOf(int[] payments) {
        int highestValue = payments[0];
        for (int payment : payments) {
            if (payment > highestValue) {
                highestValue = payment;
            }
        }
        return highestValue;
    }

    static int countAtLeast(int[] payments, int minimum) {
        int matchingCount = 0;
        for (int payment : payments) {
            if (payment >= minimum) {
                matchingCount++;
            }
        }
        return matchingCount;
    }

    static void addFees(int[] payments) {
        for (int i = 0; i < payments.length; i++) {
            if (payments[i] >= 500) {
                payments[i] += 10;
            }
        }
    }

}
