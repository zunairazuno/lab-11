package accessLab;

public class person {
        protected String name;
        private String cnic;

        public person(String name, String cnic) {
            this.name = name;
            this.cnic = cnic;
        }

        public String getCnic() {
            return cnic;
        }

        public void introduce() {
            System.out.println("Hi, I am " + name + ".");
        }
    }

