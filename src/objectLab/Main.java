package objectLab;

public class Main {
        public static void main(String[] args) {
            student s1 = new student("F24-101", "Ali", 3.4);
            student s2 = new student("F24-101", "Ali", 3.4);
            student s3 = new student("F24-102", "Ahmed", 3.7);
            System.out.println("Class name: " + s1.getClass().getName());
            System.out.println(s1);
            System.out.println("s1 == s2 : " + (s1 == s2));
            System.out.println("s1.equals(s2) : " + s1.equals(s2));
            System.out.println("s1.equals(s3) : " + s1.equals(s3));
        }
    }