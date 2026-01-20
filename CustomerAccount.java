import java.util.Scanner;

class Customer {
    int accountNumber;
    int beginningBalance;
    int totalCharges;
    int totalCredits;
    int creditLimit;

    Customer(int acc, int startBal, int charges, int credits, int limit) {
        this.accountNumber = acc;
        this.beginningBalance = startBal;
        this.totalCharges = charges;
        this.totalCredits = credits;
        this.creditLimit = limit;
    }

    void processAccount() {
        
        int newBalance = beginningBalance + totalCharges - totalCredits;
    
        System.out.println("\nAccount: " + accountNumber);
        System.out.println("New Balance: $" + newBalance);

        
        if (newBalance > creditLimit) {
            System.out.println("Credit limit exceeded");
        } 
        else {
            System.out.println("Balance is within credit limit.");
        }
    }
}

class CreditLimitTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        while (true) {
            System.out.print("\nEnter account number (or -1 to quit): ");
            int acc = input.nextInt();
            if (acc == -1) break;

            System.out.print("Enter balance at the beginning of the month: ");
            int startBal = input.nextInt();

            System.out.print("Enter total of all items charged this month: ");
            int charges = input.nextInt();

            System.out.print("Enter total of all credits applied: ");
            int credits = input.nextInt();

            System.out.print("Enter allowed credit limit: ");
            int limit = input.nextInt();

            Customer currentCustomer = new Customer(acc, startBal, charges, credits, limit);
            currentCustomer.processAccount();
        }
        
        input.close();
        System.out.println("Program terminated bye bye.");
    }
}