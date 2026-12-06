// Apstraktna klasa = šablon za sve proizvode. Ne pravi se objekat direktno,
// već je nasljeđuju PrehrambeniProizvod i TehnickiProizvod.
public abstract class Proizvod {

    private String sifra;
    private String naziv;
    private double cijena;
    private int kolicinaNaStanju;

    public Proizvod(String sifra, String naziv, double cijena, int kolicinaNaStanju) {
        this.sifra = sifra;
        this.naziv = naziv;
        this.cijena = cijena;
        this.kolicinaNaStanju = kolicinaNaStanju;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public int getKolicinaNaStanju() {
        return kolicinaNaStanju;
    }

    public void setKolicinaNaStanju(int kolicinaNaStanju) {
        this.kolicinaNaStanju = kolicinaNaStanju;
    }

    // Povećava količinu na stanju za zadatu vrijednost.
    public void dodajNaStanje(int kolicina) {
        this.kolicinaNaStanju += kolicina;
    }

    // Vrijednost zaliha = cijena * količina (koliko vrijedi sav teret na stanju).
    public double vrijednostZaliha() {
        return cijena * kolicinaNaStanju;
    }

    // Apstraktna metoda: tijelo pišu podklase (svaka vraća svoju kategoriju).
    public abstract String kategorija();

    @Override
    public String toString() {
        return "Proizvod{sifra='" + sifra + "', naziv='" + naziv + "', cijena=" + cijena
                + ", kolicinaNaStanju=" + kolicinaNaStanju + ", kategorija=" + kategorija() + "}";
    }
}
