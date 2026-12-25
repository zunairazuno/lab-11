package objectLab;
public class student {
        private String rollNo;
        private String name;
        private double cgpa;

        public student(String rollNo, String name, double cgpa) {
            this.rollNo = rollNo;
            this.name = name;
            this.cgpa = cgpa;
        }
        @Override
        public String toString() {
            return "Student[rollNo=" + rollNo + ", name=" + name
                    + ", cgpa=" + cgpa + "]";
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;

            if (obj == null || getClass() != obj.getClass())
                return false;

            student s = (student) obj;
            return rollNo.equals(s.rollNo);
        }
        @Override
        public int hashCode() {
            return rollNo.hashCode();
        }
    }