import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Skladiste {

    // HashMap: šifra -> proizvod, brz pronalazak po šifri.
    private Map<String, Proizvod> proizvodi = new HashMap<>();

    public void dodaj(Proizvod p) {
        proizvodi.put(p.getSifra(), p);
    }

    public void prikaziSve() {
        for (Proizvod p : proizvodi.values()) {
            System.out.println(p);
        }
    }

    // Stream API: max bira proizvod s najvećom cijenom.
    public Proizvod najskupljiProizvod() {
        return proizvodi.values().stream()
                .max(Comparator.comparingDouble(Proizvod::getCijena))
                .orElse(null);
    }

    // Stream API: filter zadržava samo proizvode zadate kategorije.
    public List<Proizvod> pretragaPoKategoriji(String kat) {
        return proizvodi.values().stream()
                .filter(p -> p.kategorija().equalsIgnoreCase(kat))
                .collect(Collectors.toList());
    }

    // Stream API: cast na Oznacivo i ispis oznake() svakog proizvoda.
    public void oznakeSvihProizvoda() {
        proizvodi.values().stream()
                .filter(p -> p instanceof Oznacivo)
                .map(p -> (Oznacivo) p)
                .map(Oznacivo::oznaka)
                .forEach(System.out::println);
    }

    // Vraća sve proizvode iz mape kao kolekciju (za iteraciju izvana).
    public Collection<Proizvod> getProizvodi() {
        return proizvodi.values();
    }

    // Pomoćna metoda: svi proizvodi kao lista (korisno za meni-program).
    public List<Proizvod> sviProizvodi() {
        return proizvodi.values().stream().collect(Collectors.toList());
    }

    // Pomoćna metoda: ukupan broj proizvoda u skladištu.
    public int brojProizvoda() {
        return proizvodi.size();
    }
}
