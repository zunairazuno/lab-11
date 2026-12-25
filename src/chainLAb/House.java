package chainLAb;

    public class House extends Building {
        int rooms;

        public House() {
            rooms = 1;
            System.out.println("House(): walls built");
        }

        public House(String address, int rooms) {
            super(address);
            this.rooms = rooms;
            System.out.println("House(String, int): " + rooms + " rooms built");
        }
    }
