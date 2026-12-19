package lesson01;

public class Exercise10 {
    
    public static void main(String[] args) {
        double pricePerNight = 100.0;
        int numberOfNights = 4;
        double total = pricePerNight * numberOfNights;
        exercise10(total, pricePerNight, numberOfNights);
    }



    public static void exercise10(double total, double pricePerNight, int numberOfNights) {
        System.out.println("-------------------------------------------------------------------");
        System.out.println("|                        Hotel Bill                               |");
        System.out.println("-------------------------------------------------------------------");
        System.out.println("|            Hotel Name                :Sunrise Hotel             |");
        System.out.println("|            Guest Name                :Mean Maran                |");
        System.out.println("|            Room Number               :101                       |");
        System.out.println("|            Price per Night           :$ " + pricePerNight + "                   |");
        System.out.println("|            Check-in Date             :2023-10-01                |");
        System.out.println("|            Check-out Date            :2023-10-05                |");
        System.out.println("|            Number of Nights          : " + numberOfNights + "                        |");                      
        System.out.println("|            Total                     :$" + total + "                    |");
        System.out.println("-------------------------------------------------------------------");
    }
    
}
    


    

