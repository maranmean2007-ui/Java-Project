

public class Exercise03 {

    public static void main(String[] args){

        float foodPrice = 3.00f;
        float transportationPrice = 1.50f;
        float drinkPrice = 1.00f;
        float otherExpenses = 0.50f;
        double totalCost = foodPrice + transportationPrice + drinkPrice + otherExpenses;

        System.out.println("--------------------------------------------------");
        System.out.println("|               Daily Expenses Calculator        |");
        System.out.println("--------------------------------------------------");
        System.out.println("|Food Price: $" + foodPrice + "                                |");
        System.out.println("|Transportation Price: $" + transportationPrice + "                      |");
        System.out.println("|Drink Price: $" + drinkPrice + "                               |");
        System.out.println("|Other Expenses: $" + otherExpenses + "                            |");
        System.out.println("|Total Cost: $" + totalCost + "                                |");
        System.out.println("--------------------------------------------------");

    }
    
}
