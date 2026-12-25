package salaryLab;

public class Employee {
        private String name;
        private String id;
        private double baseSalary;

        public Employee(String name, String id, double baseSalary) {
            this.name = name;
            this.id = id;
            this.baseSalary = baseSalary;
        }

        public double calculateSalary() {
            return baseSalary;
        }

        public void displayInfo() {
            System.out.println("Name: " + name);
            System.out.println("ID: " + id);
            System.out.println("Base Salary: " + baseSalary);
        }
    }
