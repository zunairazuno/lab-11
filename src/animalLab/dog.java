package animalLab;

public class dog extends animal{
        String breed;
        public void bark() {
            System.out.println(name + " says: Woof! Woof!");
        }
        public void fetch() {
            System.out.println(name + " is fetching the ball.");
        }
    }