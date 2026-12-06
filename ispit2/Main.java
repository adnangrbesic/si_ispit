public class Main {

    public static void main(String[] args) {
        Skladiste skladiste = new Skladiste();

        // POLIMORFIZAM: konkretne objekte čuvamo u promjenljivima tipa Proizvod,
        // pa se kategorija()/oznaka() pozivaju iz odgovarajuće podklase.
        Proizvod mlijeko = new PrehrambeniProizvod("P001", "Mlijeko", 2.5, 100, "15.12.2026");
        Proizvod hljeb = new PrehrambeniProizvod("P002", "Hljeb", 1.2, 0, "08.12.2026");
        Proizvod jogurt = new PrehrambeniProizvod("P003", "Jogurt", 1.8, 50, "10.12.2026");
        Proizvod laptop = new TehnickiProizvod("T001", "Laptop", 1500.0, 10, 24);
        Proizvod telefon = new TehnickiProizvod("T002", "Telefon", 900.0, 25, 12);
        Proizvod mis = new TehnickiProizvod("T003", "Miš", 25.0, 0, 24);

        skladiste.dodajProizvod(mlijeko);
        skladiste.dodajProizvod(hljeb);
        skladiste.dodajProizvod(jogurt);
        skladiste.dodajProizvod(laptop);
        skladiste.dodajProizvod(telefon);
        skladiste.dodajProizvod(mis);

        System.out.println("=== Svi proizvodi ===");
        skladiste.prikaziSveProizvode();

        System.out.println("\n=== Proizvod s najvećom vrijednošću zaliha ===");
        System.out.println(skladiste.proizvodSaNajvecomVrijednoscuZaliha());

        System.out.println("\n=== Proizvodi kategorije 'Prehrambeni' ===");
        for (Proizvod p : skladiste.pronadjiPoKategoriji("Prehrambeni")) {
            System.out.println(p);
        }

        System.out.println("\n=== Oznake svih proizvoda ===");
        skladiste.ispisiOznake();

        System.out.println("\n=== Proizvodi sa nula na stanju ===");
        for (Proizvod p : skladiste.proizvodiSaNulaNaStanju()) {
            System.out.println(p);
        }

        System.out.println("\n=== Broj proizvoda po kategorijama ===");
        System.out.println(skladiste.brojProizvodaPoKategoriji());

        System.out.println("\n=== Ukupna vrijednost zaliha po kategorijama ===");
        System.out.println(skladiste.ukupnaVrijednostZalihaPoKategoriji());

        AnalizaZaliha analiza = new AnalizaZaliha();

        System.out.println("\n=== Analiza zaliha ===");
        System.out.println("Broj proizvoda po kategoriji: " + analiza.brojProizvodaPoKategoriji(skladiste));
        System.out.println("Kategorija s najviše proizvoda: " + analiza.kategorijaSaNajvise(skladiste));
        System.out.println("Ukupna vrijednost zaliha: " + analiza.ukupnaVrijednostZaliha(skladiste));
        System.out.println("Šifre proizvoda ispod vrijednosti 1000: "
                + analiza.sifreProizvodaIspodVrijednosti(skladiste, 1000.0));

        skladiste.obrisiProizvod("T003");
        System.out.println("\nNakon brisanja T003, pronađi T003: " + skladiste.pronadjiProizvod("T003"));
    }
}
