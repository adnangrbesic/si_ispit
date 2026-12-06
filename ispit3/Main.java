public class Main {

    public static void main(String[] args) {
        Skladiste skladiste = new Skladiste();

        // POLIMORFIZAM: objekte čuvamo kao Proizvod, a metode se pozivaju iz podklasa.
        Proizvod mlijeko = new PrehrambeniProizvod("P001", "Mlijeko", 2.5, "15.12.2026");
        Proizvod hljeb = new PrehrambeniProizvod("P002", "Hljeb", 1.2, "08.12.2026");
        Proizvod laptop = new TehnickiProizvod("T001", "Laptop", 1500.0, 24);
        Proizvod telefon = new TehnickiProizvod("T002", "Telefon", 900.0, 12);

        skladiste.dodaj(mlijeko);
        skladiste.dodaj(hljeb);
        skladiste.dodaj(laptop);
        skladiste.dodaj(telefon);

        System.out.println("=== Svi proizvodi ===");
        skladiste.prikaziSve();

        System.out.println("\n=== Najskuplji proizvod ===");
        System.out.println(skladiste.najskupljiProizvod());

        System.out.println("\n=== Proizvodi kategorije 'Tehnički' ===");
        for (Proizvod p : skladiste.pretragaPoKategoriji("Tehnički")) {
            System.out.println(p);
        }

        System.out.println("\n=== Oznake svih proizvoda ===");
        skladiste.oznakeSvihProizvoda();
    }
}
