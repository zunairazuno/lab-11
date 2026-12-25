package storeLab;

    public class electronics extends Product {
        int warrantyMonths;
        int watts;

        public electronics(String id, String name, double price,
                           int warrantyMonths, int watts) {
            super(id, name, price);
            this.warrantyMonths = warrantyMonths;
            this.watts = watts;
        }

        public void showElectronics() {
            super.showProduct();
            System.out.println("Warranty: " + warrantyMonths
                    + " months, Power: " + watts + "W");
        }
    }

