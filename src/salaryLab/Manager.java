package salaryLab;

    public class Manager extends Employee {
        private double bonus;
        private int teamSize;

        public Manager(String name, String id, double baseSalary,
                       double bonus, int teamSize) {
            super(name, id, baseSalary);
            this.bonus = bonus;
            this.teamSize = teamSize;
        }

        @Override
        public double calculateSalary() {
            return super.calculateSalary() + bonus;
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Bonus: " + bonus);
            System.out.println("Team Size: " + teamSize);
            System.out.println("Total Salary: " + calculateSalary());
        }
    }

