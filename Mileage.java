import java.util.Scanner;

public class Mileage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalMiles = 0;
        int totalGallons = 0;

        while (true) {
            System.out.println("Enter miles driven (-1 to quit): ");
            int miles = sc.nextInt();
            if (miles == -1) break;

            System.out.println("Enter gallons used: ");
            int gallons = sc.nextInt();

            double mpg = (double) miles / gallons;
            System.out.printf("Trip MPG: %.2f\n", mpg);

            totalMiles += miles;
            totalGallons += gallons;

            double totalmpg = (double) totalMiles / totalGallons;
            System.out.printf("Combined MPG so far: %.2f\n\n", totalmpg);
        }
    }
}
