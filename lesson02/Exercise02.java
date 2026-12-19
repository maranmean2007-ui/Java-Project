public class Exercise02 {
    
    
    public static void main(String[] args){

        double priceOfPureWater = 0.50;
        int numberOfBottles = 2;
        double priceOfBread = 1.50;
        int numberOfBreads = 3;
        double totalCost = (priceOfPureWater * numberOfBottles) + (priceOfBread * numberOfBreads);

        System.out.println("--------------------------------------------------");
        System.out.println("|               Shopping Calculator              |");
        System.out.println("--------------------------------------------------");
        System.out.println("|Price of Pure Water: $" + priceOfPureWater + "                       |");
        System.out.println("|Number of Bottles: " + numberOfBottles + "                            |");
        System.out.println("|Price of Bread: $" + priceOfBread + "                            |");
        System.out.println("|Number of Breads: " + numberOfBreads + "                             |");
        System.out.println("|Total Cost: $" + totalCost + "                                |");
        System.out.println("--------------------------------------------------");
    }
}


