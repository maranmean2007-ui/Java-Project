package bankaccountsystem;
import java.util.Scanner;
import java.math.BigDecimal;

public class BankAccount {
    public static void main(String[] args) {

        System.out.println("Bank Account System");

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Customer Name: ");
        String customerName = input.nextLine(); 

        BigDecimal balance = new BigDecimal("100.00");
        System.out.printf("Initial Balance: $" + balance );

        System.out.println("Enter Deposit Amount: ");
        BigDecimal depositAmount = input.nextBigDecimal();

        if (depositAmount.compareTo(BigDecimal.ZERO) > 0) {
            balance = balance.add(depositAmount);
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Invalid Deposit Amount.");
        }

        

    } 
}  