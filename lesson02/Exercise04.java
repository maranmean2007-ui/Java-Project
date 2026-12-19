public class Exercise04 {

    public static void main(String[] args){

        int firstSavings = 50;
        int additionalSavingsPerWeek = 10;
        int durationInWeeks = 8;
        int totalAdditionalSavings = additionalSavingsPerWeek * durationInWeeks;
        int totalAmountAfterEightWeeks = firstSavings + totalAdditionalSavings;

        System.out.println("--------------------------------------------------");
        System.out.println("|               Savings Calculator               |");
        System.out.println("--------------------------------------------------");
        System.out.println("|First Savings: $" + firstSavings + "                              |");
        System.out.println("|Additional Savings per Week: $" + additionalSavingsPerWeek + "                |");
        System.out.println("|Duration (Weeks): " + durationInWeeks + "                             |");
        System.out.println("|Total Additional Savings: $" + totalAdditionalSavings + "                   |");
        System.out.println("|Total Amount after " + durationInWeeks + " Weeks: $" + totalAmountAfterEightWeeks + "                |");
        System.out.println("--------------------------------------------------");

    }
    
}

    

