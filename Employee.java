class Employee {
    String firstName;
    String lastName;
    double monthlySalary;

    Employee(String firstName, String lastName, double monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        if (monthlySalary > 0) this.monthlySalary = monthlySalary;
    }

    double getYearlySalary() {
        return monthlySalary * 12;
    }

    void applyRaise(double percentage) {
        this.monthlySalary += this.monthlySalary * (percentage / 100);
    }

    String getFullName() { return firstName + " " + lastName; }
}


class EmployeeTest {
    public static void main(String[] args) {
        Employee e1 = new Employee("John", "Doe", 3000.0);
        Employee e2 = new Employee("Jane", "Smith", 4000.0);

        System.out.printf("%s Yearly: $%.2f\n", e1.getFullName(), e1.getYearlySalary());
        System.out.printf("%s Yearly: $%.2f\n", e2.getFullName(), e2.getYearlySalary());

        e1.applyRaise(10);
        e2.applyRaise(10);

        System.out.println("After 10% Raise ");
        System.out.printf("%s New Yearly: $%.2f\n", e1.getFullName(), e1.getYearlySalary());
    }
}
