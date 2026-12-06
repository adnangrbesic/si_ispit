import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Skladiste {

    // HashMap: šifra proizvoda -> proizvod. Ključ je šifra, pa je
    // pronalazak proizvoda po šifri vrlo brz.
    private Map<String, Proizvod> proizvodi = new HashMap<>();

    public void dodajProizvod(Proizvod p) {
        proizvodi.put(p.getSifra(), p);
    }

    public void obrisiProizvod(String sifra) {
        proizvodi.remove(sifra);
    }

    public Proizvod pronadjiProizvod(String sifra) {
        return proizvodi.get(sifra);
    }

    // Stream API: od svih proizvoda biramo onaj s NAJVEĆOM vrijednošću zaliha.
    // max(...) upoređuje proizvode po metodi vrijednostZaliha().
    public Proizvod proizvodSaNajvecomVrijednoscuZaliha() {
        return proizvodi.values().stream()
                .max(Comparator.comparingDouble(Proizvod::vrijednostZaliha))
                .orElse(null);
    }

    public void prikaziSveProizvode() {
        for (Proizvod p : proizvodi.values()) {
            System.out.println(p);
        }
    }

    // Stream API: filter zadržava samo proizvode zadate kategorije,
    // rezultat se skuplja u novu listu.
    public List<Proizvod> pronadjiPoKategoriji(String kategorija) {
        return proizvodi.values().stream()
                .filter(p -> p.kategorija().equalsIgnoreCase(kategorija))
                .collect(Collectors.toList());
    }

    // Stream API: grupisanje po kategoriji (groupingBy) + sabiranje vrijednosti
    // zaliha unutar svake grupe (summingDouble). Rezultat: mapa kategorija -> ukupno.
    public Map<String, Double> ukupnaVrijednostZalihaPoKategoriji() {
        return proizvodi.values().stream()
                .collect(Collectors.groupingBy(Proizvod::kategorija,
                        Collectors.summingDouble(Proizvod::vrijednostZaliha)));
    }

    // Stream API: grupisanje po kategoriji + summingInt(p -> 1) prebrojava
    // proizvode u grupi i vraća Map<String, Integer> (isto kao u AnalizaZaliha).
    public Map<String, Integer> brojProizvodaPoKategoriji() {
        return proizvodi.values().stream()
                .collect(Collectors.groupingBy(Proizvod::kategorija, Collectors.summingInt(p -> 1)));
    }

    // Stream API: filter zadržava samo proizvode kojima je količina 0.
    public List<Proizvod> proizvodiSaNulaNaStanju() {
        return proizvodi.values().stream()
                .filter(p -> p.getKolicinaNaStanju() == 0)
                .collect(Collectors.toList());
    }

    // Stream API: instanceof provjerava da li proizvod ima oznaku (Oznacivo),
    // zatim se objekat "prebacuje" (cast) na Oznacivo i ispisuje njegova oznaka().
    public void ispisiOznake() {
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
