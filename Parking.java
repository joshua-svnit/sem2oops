import java.util.Scanner;

class Parking{
    

    static double calculateCharges(double hours) {
        double fee = 2.00; 

        if (hours > 3.0) {
            
            double extraHours = Math.ceil(hours - 3.0);
            fee += extraHours * 0.50;
        }

        
        if (fee > 10.00) {
            fee = 10.00;
        }

        return fee;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double runningTotal = 0.0;
        String choice;

        System.out.println("Receipt");

        do {
            System.out.print("\nEnter hours parked for the current customer: ");
            double hours = sc.nextDouble();

            
            double currentCharge = calculateCharges(hours);
            
           
            runningTotal += currentCharge;

            
            System.out.printf("Customer Charge: $%.2f\n", currentCharge);
            System.out.printf("Total Receipts for Yesterday: $%.2f\n", runningTotal);

            System.out.print("\nEnter another customer? (yes/no): ");
            choice = sc.next();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\nFinal Daily Total: $" + String.format("%.2f", runningTotal));
        sc.close();
    }
}
