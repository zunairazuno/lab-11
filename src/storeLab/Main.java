package storeLab;

public class Main {
        public static void main(String[] args) {
            electronics[] e = {
                    new electronics("E1", "Microwave", 32000, 12, 900),
                    new electronics("E2", "LED TV", 85000, 24, 120),
                    new electronics("E3", "Iron", 4500, 6, 1000)
            };
            for (int i = 0; i < e.length; i++) {
                if (e[i].getPrice() > 50000) {
                    e[i].applyDiscount(10);
                    e[i].showElectronics();
                    System.out.println("10% discount applied");
                } else {
                    e[i].showElectronics();
                }
            }
        }
    }
