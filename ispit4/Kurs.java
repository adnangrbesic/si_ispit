import java.util.ArrayList;
import java.util.List;

// Apstraktna klasa: zajednički šablon za sve kurseve.
// "implements Ocjenjivo" znači da mora implementirati prosjecnaOcjena().
public abstract class Kurs implements Ocjenjivo {

    private String id;
    private String naziv;
    private double cijena;
    // Lista ocjena jer jedan kurs može imati više ocjena (npr. 8, 9, 10).
    private List<Integer> ocjene;

    public Kurs(String id, String naziv, double cijena) {
        this.id = id;
        this.naziv = naziv;
        this.cijena = cijena;
        this.ocjene = new ArrayList<>(); // više ocjena
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv; // daješ naziv toj instanci po proslijeđenom nazivu
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public List<Integer> getOcjene() {
        return ocjene;
    }

    // Dodaje jednu ocjenu u listu.
    public void dodajOcjenu(int ocjena) {
        ocjene.add(ocjena);
    }

    // Stream API: ocjene pretvaramo u brojeve (mapToInt), računamo prosjek
    // (average); ako nema ocjena, vraćamo 0.0 (orElse).
    @Override
    public double prosjecnaOcjena() {
        return ocjene.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    // Apstraktna metoda: svaka podklasa vraća naziv svog tipa kursa.
    public abstract String tipKursa();

    @Override
    public String toString() {
        return "Kurs{id='" + id + "', naziv='" + naziv + "', cijena=" + cijena
                + ", tip=" + tipKursa() + ", prosjecnaOcjena=" + prosjecnaOcjena() + "}";
    }
}
