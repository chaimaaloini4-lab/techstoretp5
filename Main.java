package techstore;

public class Main {
    public static void main(String[] args) {
        OrdinateurDeBureau pcBureau = new OrdinateurDeBureau(
                1, "PC Fixe Pro", "REF-PC-01", 1800.0,
                24.0, "Intel i5", 16, SystemeExploitation.Windows,
                1000, "GTX 1650", "500W Bronze");

        OrdinateurPortable pcPortable = new OrdinateurPortable(
                2, "Laptop Slim", "REF-LP-02", 2200.0,
                15.6, "Ryzen 7", 16, SystemeExploitation.Ubuntu,
                512, "Radeon Vega", 5000L);

        Mobile tel = new Mobile(
                3, "Smartphone X", "REF-MB-03", 1250.0,
                6.5, "Snapdragon", 8, SystemeExploitation.Android,
                48.0, 12.0, 2, 4500L);

        ComposantStockage ssd = new ComposantStockage(
                4, "SSD NVMe", "REF-ST-04", 250.0, 1000);

        Peripheriques souris = new Peripheriques(
                5, "Souris Sans Fil", "REF-PR-05", 60.0,
                "Bluetooth", "USB-C");

        System.out.println(pcBureau + " -> Garantie : " + pcBureau.garantirAppareil() + " an(s)");
        System.out.println(pcPortable + " -> Garantie : " + pcPortable.garantirAppareil() + " an(s)");
        System.out.println(tel + " -> Garantie : " + tel.garantirAppareil() + " an(s)");
        System.out.println(ssd + " -> Garantie : " + ssd.garantirAppareil() + " an(s)");
        System.out.println(souris);
    }
}