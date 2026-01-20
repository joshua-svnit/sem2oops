import java.util.Scanner;

class DrivingCost {
    
    double totalMilesPerDay;
    double costPerGallon;
    double averageMilesPerGallon;
    double parkingFeesPerDay;
    double tollsPerDay;

   
     DrivingCost(double miles, double gasCost, double mpg, double parking, double tolls) {
        this.totalMilesPerDay = miles;
        this.costPerGallon = gasCost;
        this.averageMilesPerGallon = mpg;
        this.parkingFeesPerDay = parking;
        this.tollsPerDay = tolls;
    }

   
    double calculateDailyCost() {
        double gasolineCost = (totalMilesPerDay / averageMilesPerGallon) * costPerGallon;
        return gasolineCost + parkingFeesPerDay + tollsPerDay;
    }

   
    void displayCost() {
        double totalCost = calculateDailyCost();
        System.out.println("\n--- Daily Driving Cost Report ---");
        System.out.printf("Total Miles Driven: %.2f miles\n", totalMilesPerDay);
        System.out.printf("Your daily cost of driving to work is: $%.2f\n", totalCost);
        System.out.println("----------------------------------");
        System.out.println("Consider carpooling to save money and reduce carbon emissions!");
    }
}

class DrivingCostCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Daily Driving Cost Estimator");

        // Input gathering
        System.out.print("Enter total miles driven per day: ");
        double miles = sc.nextDouble();

        System.out.print("Enter cost per gallon of gasoline: ");
        double gasCost = sc.nextDouble();

        System.out.print("Enter average miles per gallon (MPG): ");
        double mpg =sc.nextDouble();

        System.out.print("Enter average parking fees per day: ");
        double parking =sc.nextDouble();

        System.out.print("Enter daily tolls: ");
        double tolls =sc.nextDouble();

        
        DrivingCost car1 = new DrivingCost(miles, gasCost, mpg, parking, tolls);

        car1.displayCost();

        sc.close();
    }
}


