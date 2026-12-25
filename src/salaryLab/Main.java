package salaryLab;

public class Main {
        public static void main(String[] args) {
            Employee e = new Employee("Sana", "E-07", 70000);

            Manager m = new Manager("Hassan", "M-01", 120000, 30000, 6);

            e.displayInfo();
            System.out.println("-------------------");
            System.out.println("Total Salary: " + e.calculateSalary());

            System.out.println("-------------------");
            m.displayInfo();
        }
    }

