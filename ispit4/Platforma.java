import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Platforma {

    // HashMap: id kursa -> kurs. Ključ je id, pa je pronalazak po id-ju brz.

    // definicija hashmapa sa google-a (zapamti): podatkovna struktura u programiranju koja čuva podatke 
    // kao parove ključ → vrijednost i omogućava vrlo brzo pronalaženje, dodavanje 
    // i brisanje vrijednosti na osnovu ključa
    private Map<String, Kurs> kursevi = new HashMap<>();

    public void dodajKurs(Kurs k) {
        kursevi.put(k.getId(), k);
    }

    public void obrisiKurs(String id) {
        kursevi.remove(id);
    }

    public Kurs pronadjiKurs(String id) {
        return kursevi.get(id);
    }

    public void ispisiSve() {
        for (Kurs k : kursevi.values()) {
            System.out.println(k);
        }
    }

    // Stream API: max bira kurs s najvećom cijenom.
    public Kurs najskupljiKurs() {
        return kursevi.values().stream()
                .max(Comparator.comparingDouble(Kurs::getCijena)) // Jer je cijena tip double.
                .orElse(null);
    }

    // Stream API: max bira kurs s najvećom prosječnom ocjenom.
    public Kurs kursSaNajvecomProsjecnomOcjenom() {
        return kursevi.values().stream()
                .max(Comparator.comparingDouble(Kurs::prosjecnaOcjena))
                .orElse(null);
    }

    // Stream API: filter zadržava kurseve skuplje od zadate cijene.
    public List<Kurs> kurseviSkupljiOd(double cijena) {
        return kursevi.values().stream()
                .filter(k -> k.getCijena() > cijena)
                .collect(Collectors.toList());
    }

    // Stream API: groupingBy grupiše kurseve po tipu -> mapa tip -> lista kurseva.
    public Map<String, List<Kurs>> grupisiPoTipu() {
        return kursevi.values().stream()
                .collect(Collectors.groupingBy(Kurs::tipKursa));
    }

    // Stream API: mapToDouble pretvara kurs u njegovu cijenu, sum() ih sabira.
    public double ukupnaVrijednost() {
        return kursevi.values().stream()
                .mapToDouble(Kurs::getCijena)
                .sum();
    }

    // Stream API: grupisanje po tipu + averagingDouble računa prosječnu cijenu
    // unutar svake grupe.
    public Map<String, Double> prosjecnaCijenaPoTipu() {
        return kursevi.values().stream()
                .collect(Collectors.groupingBy(Kurs::tipKursa,
                        Collectors.averagingDouble(Kurs::getCijena)));
    }

    // Stream API: sorted sortira po prosječnoj ocjeni, a reversed() okreće
    // redoslijed da bude opadajući (od najveće ocjene prema najmanjoj).
    public List<Kurs> sortirajPoProsjekuOpadajuce() {
        return kursevi.values().stream()
                .sorted(Comparator.comparingDouble(Kurs::prosjecnaOcjena).reversed())
                .collect(Collectors.toList());
    }

    // Prvo prebrojimo kurseve po tipu (groupingBy + counting), zatim iz mape
    // nađemo unos s najvećim brojem i vratimo njegov ključ (tip kursa).
    public String tipSaNajviseInstanci() {
        return kursevi.values().stream()
                .collect(Collectors.groupingBy(Kurs::tipKursa, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    // Vraća sve kurseve iz mape kao kolekciju (za iteraciju izvana).
    public Collection<Kurs> getKursevi() {
        return kursevi.values();
    }

    // Pomoćna metoda: svi kursevi kao lista (korisno za meni-program).
    public List<Kurs> sviKursevi() {
        return kursevi.values().stream().collect(Collectors.toList());
    }

    // Pomoćna metoda: ukupan broj kurseva.
    public int brojKurseva() {
        return kursevi.size();
    }
}
