public class UpiValidator {
    public static void main(String[] args) {
        String[] rawIds = {"  Sujal@OKbank ", "peter.okbank", "@ybl", "paul@", "riya@paytm", "sas@ybl", "a@@ybl"};
        int validCount = 0;
        int okBankCount = 0;
        for(int i = 0; i < rawIds.length; i++) {
            String cleanId = clean(rawIds[i]);
            if(isValidUpi(cleanId)) {
                System.out.println("Masked ID: " + maskName(cleanId));
                System.out.println("Bank: " + bankOf(cleanId));
                if(bankOf(cleanId).equalsIgnoreCase("okbank")) {
                    okBankCount++;
                }
                validCount++;
            }
            else {
                System.out.println("Invalid: " + cleanId);
            }
        }
        System.out.println("No. of Valid IDs: " + validCount);
        System.out.println("No. of IDs contains okbank: " + okBankCount);
    }

    static String clean(String rawId) {
        return rawId.strip().toLowerCase();
    }

    static boolean isValidUpi(String upiId) {
        int count = 0;
        for(int i = 0; i < upiId.length(); i++){
            if(upiId.charAt(i) == '@') {
                count++;
            }
        }
        return !upiId.startsWith("@") && !upiId.endsWith("@") && count == 1;
    }

    static String bankOf(String upiId) {
        int startIndex = upiId.indexOf("@") + 1;
        return upiId.substring(startIndex);
    }

    static String maskName(String upiId) {
        int index = upiId.indexOf("@");
        String masked = upiId.substring(0,1);
        for(int i = 1; i < index; i++) {
            masked += "*";
        }
        String sub = upiId.substring(index);
        masked = masked.concat(sub);
        return masked;
    }
}
