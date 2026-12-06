import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AnalizaZaliha {

    // Grupisanje po kategoriji; summingInt(p -> 1) svakom proizvodu dodaje 1,
    // pa dobijamo mapu kategorija -> broj proizvoda (tip Integer).
    public Map<String, Integer> brojProizvodaPoKategoriji(Skladiste s) {
        return s.getProizvodi().stream()
                .collect(Collectors.groupingBy(Proizvod::kategorija, Collectors.summingInt(p -> 1)));
    }

    // Prvo prebrojimo proizvode po kategorijama, zatim iz te mape (entrySet)
    // nađemo unos s najvećom vrijednošću i vratimo njegov KLJUČ (ime kategorije).
    public String kategorijaSaNajvise(Skladiste s) {
        return s.getProizvodi().stream()
                .collect(Collectors.groupingBy(Proizvod::kategorija, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    // mapToDouble pretvara svaki proizvod u vrijednost njegovih zaliha,
    // a sum() sve te vrijednosti sabira.
    public double ukupnaVrijednostZaliha(Skladiste s) {
        return s.getProizvodi().stream()
                .mapToDouble(Proizvod::vrijednostZaliha)
                .sum();
    }

    // filter zadržava proizvode ispod zadatog praga, map pretvara proizvod u
    // njegovu šifru, a rezultat se skuplja u listu šifri.
    public List<String> sifreProizvodaIspodVrijednosti(Skladiste s, double prag) {
        return s.getProizvodi().stream()
                .filter(p -> p.vrijednostZaliha() < prag)
                .map(Proizvod::getSifra)
                .collect(Collectors.toList());
    }
}
