package chainLAb;

public class Building {
        protected String address;

        public Building() {
            address = "Unknown";
            System.out.println("Building(): foundation laid");
        }

        public Building(String address) {
            this.address = address;
            System.out.println("Building(String): foundation laid at " + address);
        }
    }

