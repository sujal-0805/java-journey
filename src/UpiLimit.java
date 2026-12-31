public class UpiLimit {
    public static void main(String[] args) {
        int limit = 1000;
        int usedAmount = 0;
        int declinedPayments = 0;
        for (int i = 1; i <= 5; i++) {
            int amount = i * 100;
            if (isAllowed(amount, usedAmount, limit)) {
                usedAmount = addPayment(usedAmount, amount);
                System.out.println("Approved: " + amount);
            } else {
                System.out.println("Declined: " + amount);
                declinedPayments++;
            }
        }
        System.out.println("Amount used: " + usedAmount);
        System.out.println("Remaining Limit: " + (limit - usedAmount));
        System.out.println("No. of payment declined: " + declinedPayments);
        System.out.println("Negative amount allowed: " + isAllowed(-100, 0, limit));
    }

    static boolean isAllowed(int amount, int usedAmount, int limit) {
        return amount > 0 && (usedAmount + amount) <= limit;
    }

    static int addPayment(int usedAmount, int amount) {
        return usedAmount + amount;
    }

}
