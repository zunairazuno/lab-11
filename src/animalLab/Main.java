package animalLab;

public class Main {
        public static void main(String[] args) {
            dog d = new dog();
            d.name = "Bruno";
            d.age = 3;
            d.breed = "German Shepherd";
            d.eat();
            d.sleep();
            d.showDetails();
            System.out.println("Breed: " + d.breed);
            d.bark();
            d.fetch();
        }
    }