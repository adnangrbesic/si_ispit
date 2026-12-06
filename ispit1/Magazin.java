import java.util.List;
import java.util.stream.Collectors;

// Isto kao Udžbenik: nasljeđuje Publikaciju i implementira Iznajmljivanje.
public class Magazin extends Publikacija implements Iznajmljivanje {

    private String izdavac;
    private boolean iznajmljen;

    public Magazin(String naslov, int godinaIzdanja, String izdavac) {
        super(naslov, godinaIzdanja);
        this.izdavac = izdavac;
    }

    public String getIzdavac() {
        return izdavac;
    }

    @Override
    public void iznajmiKnjigu() {
        if (iznajmljen) {
            System.out.println("Magazin '" + getNaslov() + "' je već iznajmljen.");
        } else {
            iznajmljen = true;
            System.out.println("Magazin '" + getNaslov() + "' je iznajmljen.");
        }
    }

    @Override
    public void vratiKnjigu() {
        if (!iznajmljen) {
            System.out.println("Magazin '" + getNaslov() + "' nije iznajmljen.");
        } else {
            iznajmljen = false;
            System.out.println("Magazin '" + getNaslov() + "' je vraćen.");
        }
    }

    @Override
    public String toString() {
        return "Magazin{naslov='" + getNaslov() + "', godinaIzdanja=" + getGodinaIzdanja()
                + ", izdavac='" + izdavac + "'}";
    }

    // Stream API: filter zadržava samo magazine čiji izdavač odgovara traženom,
    // collect(Collectors.toList()) vraća filtrirane magazine kao novu listu.
    public static List<Magazin> magaziniOdIzdavaca(List<Magazin> magazini, String nazivIzdavaca) {
        return magazini.stream()
                .filter(m -> m.getIzdavac().equalsIgnoreCase(nazivIzdavaca))
                .collect(Collectors.toList());
    }
}
