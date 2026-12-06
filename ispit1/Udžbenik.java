import java.util.List;

// "extends Publikacija" -> nasljeđuje naslov i godinu izdanja iz Publikacije
// "implements Iznajmljivanje" -> obavezno implementira iznajmiKnjigu i vratiKnjigu
public class Udžbenik extends Publikacija implements Iznajmljivanje {

    private String predmet;
    private boolean iznajmljen;

    // super(...) poziva konstruktor roditeljske klase Publikacija
    public Udžbenik(String naslov, int godinaIzdanja, String predmet) {
        super(naslov, godinaIzdanja);
        this.predmet = predmet;
    }

    public String getPredmet() {
        return predmet;
    }

    public boolean isIznajmljen() {
        return iznajmljen;
    }

    @Override
    public void iznajmiKnjigu() {
        if (iznajmljen) {
            System.out.println("Udžbenik '" + getNaslov() + "' je već iznajmljen.");
        } else {
            iznajmljen = true;
            System.out.println("Udžbenik '" + getNaslov() + "' je iznajmljen.");
        }
    }

    @Override
    public void vratiKnjigu() {
        if (!iznajmljen) {
            System.out.println("Udžbenik '" + getNaslov() + "' nije iznajmljen.");
        } else {
            iznajmljen = false;
            System.out.println("Udžbenik '" + getNaslov() + "' je vraćen.");
        }
    }

    @Override
    public String toString() {
        return "Udžbenik{naslov='" + getNaslov() + "', godinaIzdanja=" + getGodinaIzdanja()
                + ", predmet='" + predmet + "'}";
    }

    // Stream API: svaki udžbenik pretvaramo u njegovu godinu (mapToInt),
    // zatim računamo prosjek (average). orElse(0.0) je rezultat ako je lista prazna.
    public static double prosjecanBrojGodinaIzdavanja(List<Udžbenik> udzbenici) {
        return udzbenici.stream()
                .mapToInt(Udžbenik::getGodinaIzdanja)
                .average()
                .orElse(0.0);
    }

    // Stream API: filter zadržava samo udžbenike izdane NAKON zadate godine, 
    // obavezno je naučiti kako (x -> x.metoda()) provjere rade
    // count() prebroji koliko ih je ostalo.
    public static long brojUdžbenikaIzdanihNakon(List<Udžbenik> udzbenici, int godina) {
        return udzbenici.stream()
                .filter(u -> u.getGodinaIzdanja() > godina)
                .count();
    }
}
