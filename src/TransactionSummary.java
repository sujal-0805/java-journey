public class TransactionSummary {
    public static void main(String[] args) {
        long transactionId = 9876543210L;
        String payerName = "Sujal";
        char payerInitial = 'S';
        int totalItems = 1;
        double itemPrice = 200000.99;
        boolean isPaid = false;
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payer Name: " + payerName);
        System.out.println("Payer Initial: " + payerInitial);
        System.out.println("Total Items: " + totalItems);
        System.out.println("Item Price: " + itemPrice);
        System.out.println("Payment Status: " + isPaid);
        isPaid = true;
        System.out.println("Payment Status: " + isPaid);
    }
}
