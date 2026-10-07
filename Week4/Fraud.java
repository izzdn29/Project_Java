package Week4;

public class Fraud {
    public static void main(String [] args) {
        String finalStatus = "";
        String accountsStatus = "";
        int transactionAmount = 1000;
        int balance = 250000;
        boolean isOverseas = true;

        if (accountsStatus.equalsIgnoreCase("BLACK-LISTED")){
            finalStatus = "REJECTED_BLACKLIST";
        } else if (transactionAmount>10000){
            finalStatus = "REJECTED_BALANCE";
        } else if (isOverseas && transactionAmount>2000){
            finalStatus = "FLAGGED_FRAUD";
        } else if (accountsStatus.equals("SUSPICIOUS") && transactionAmount>500){
            finalStatus = "REQUIRE_OTP_SUSPICIOUS";
        } else {
            finalStatus = "APPROVED";
        }

        System.out.println(finalStatus.toLowerCase());
        System.out.println(finalStatus.charAt(finalStatus.length()-1));
    }
}
