package animalLab;

public class animal {
        String name;
        int age;
        public void eat() {
            System.out.println(name + " is eating.");
        }
        public void sleep() {
            System.out.println(name + " is sleeping.");
        }
        public void showDetails() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }