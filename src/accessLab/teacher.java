package accessLab;

public class teacher extends person{
        String subject;
        double salary;

        public teacher(String name, String cnic, String subject, double salary) {
            super(name, cnic);
            this.subject = subject;
            this.salary = salary;
        }

        public void teach() {
            System.out.println(name + " (CNIC " + getCnic()
                    + ") teaches " + subject + ". Salary: " + salary);
        }
    }

