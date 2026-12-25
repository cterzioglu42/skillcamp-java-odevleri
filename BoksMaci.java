public class BoksMaci {
    static class Fighter {
        String name;
        int damage, health, weight;
        double dodge;

        Fighter(String name, int damage, int health, int weight, double dodge) {
            this.name = name;
            this.damage = damage;
            this.health = health;
            this.weight = weight;
            this.dodge = dodge;
        }

        void hit(Fighter foe) {
            System.out.println(name + " => " + foe.name + " " + damage + " hasar vurdu.");
            if (Math.random() * 100 <= foe.dodge) {
                System.out.println(foe.name + " gelen hasarı savurdu.");
                return;
            }
            foe.health = Math.max(0, foe.health - damage);
        }
    }

    static class Ring {
        Fighter f1, f2;
        int minWeight, maxWeight;

        Ring(Fighter f1, Fighter f2, int minWeight, int maxWeight) {
            this.f1 = f1;
            this.f2 = f2;
            this.minWeight = minWeight;
            this.maxWeight = maxWeight;
        }

        boolean sikletUygun(Fighter f) {
            return f.weight >= minWeight && f.weight <= maxWeight;
        }

        void run() {
            if (!sikletUygun(f1) || !sikletUygun(f2)) {
                System.out.println("Sporcuların sikletleri uymuyor.");
                return;
            }
            boolean f1Baslar = Math.random() < 0.5;
            Fighter vuran = f1Baslar ? f1 : f2;
            Fighter savunan = f1Baslar ? f2 : f1;
            System.out.println("Maça " + vuran.name + " başlıyor.");
            while (savunan.health > 0) {
                vuran.hit(savunan);
                System.out.println(savunan.name + " sağlık: " + savunan.health);
                if (savunan.health == 0) break;
                Fighter gecici = vuran;
                vuran = savunan;
                savunan = gecici;
            }
            System.out.println("Kazanan: " + vuran.name);
        }
    }

    public static void main(String[] args) {
        Fighter marc = new Fighter("Marc", 15, 100, 90, 20);
        Fighter alex = new Fighter("Alex", 10, 95, 100, 40);
        new Ring(marc, alex, 90, 100).run();
    }
}
