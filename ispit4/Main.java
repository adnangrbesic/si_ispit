import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Platforma platforma = new Platforma();

        // POLIMORFIZAM: svi konkretni kursevi čuvaju se u promjenljivim tipa Kurs,
        // pa se tipKursa()/prosjecnaOcjena() pozivaju iz odgovarajuće podklase.
        Kurs java = new ProgramerskiKurs("K001", "Java programiranje", 500.0, "Java");
        Kurs python = new ProgramerskiKurs("K002", "Python osnove", 350.0, "Python");
        Kurs web = new ProgramerskiKurs("K003", "Web razvoj", 600.0, "JavaScript");
        Kurs engleski = new JezickiKurs("K004", "Engleski A2", 200.0, "Osnovni");
        Kurs njemacki = new JezickiKurs("K005", "Njemački B1", 250.0, "Srednji");
        Kurs francuski = new JezickiKurs("K006", "Francuski A1", 180.0, "Osnovni");

        java.dodajOcjenu(9);
        java.dodajOcjenu(10);
        java.dodajOcjenu(8);

        python.dodajOcjenu(7);
        python.dodajOcjenu(8);

        web.dodajOcjenu(10);
        web.dodajOcjenu(9);
        web.dodajOcjenu(9);

        engleski.dodajOcjenu(6);
        engleski.dodajOcjenu(7);

        njemacki.dodajOcjenu(8);
        njemacki.dodajOcjenu(9);
        njemacki.dodajOcjenu(8);

        francuski.dodajOcjenu(5);
        francuski.dodajOcjenu(6);

        platforma.dodajKurs(java);
        platforma.dodajKurs(python);
        platforma.dodajKurs(web);
        platforma.dodajKurs(engleski);
        platforma.dodajKurs(njemacki);
        platforma.dodajKurs(francuski);

        System.out.println("=== Svi kursevi ===");
        platforma.ispisiSve();

        System.out.println("\n=== Najskuplji kurs ===");
        System.out.println(platforma.najskupljiKurs());

        System.out.println("\n=== Kurs s najvećom prosječnom ocjenom ===");
        System.out.println(platforma.kursSaNajvecomProsjecnomOcjenom());

        System.out.println("\n=== Kursevi skuplji od 300 ===");
        for (Kurs k : platforma.kurseviSkupljiOd(300.0)) {
            System.out.println(k);
        }

        System.out.println("\n=== Grupisanje po tipu ===");
        Map<String, List<Kurs>> grupe = platforma.grupisiPoTipu();
        for (Map.Entry<String, List<Kurs>> e : grupe.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue().size() + " kursa");
        }

        System.out.println("\n=== Ukupna vrijednost svih kurseva ===");
        System.out.println(platforma.ukupnaVrijednost());

        System.out.println("\n=== Prosječna cijena po tipu ===");
        System.out.println(platforma.prosjecnaCijenaPoTipu());

        System.out.println("\n=== Kursevi sortirani po prosječnoj ocjeni (opadajuće) ===");
        for (Kurs k : platforma.sortirajPoProsjekuOpadajuce()) {
            System.out.println(k.getNaziv() + " - prosjek: " + k.prosjecnaOcjena());
        }

        System.out.println("\n=== Tip s najviše instanci ===");
        System.out.println(platforma.tipSaNajviseInstanci());

        platforma.obrisiKurs("K006");
        System.out.println("\nNakon brisanja K006, pronađi K006: " + platforma.pronadjiKurs("K006"));
    }
}
