// Apstraktna klasa: šablon za sve proizvode, nasljeđuju je
// PrehrambeniProizvod i TehnickiProizvod.
public abstract class Proizvod {

    private String sifra;
    private String naziv;
    private double cijena;

    public Proizvod(String sifra, String naziv, double cijena) {
        this.sifra = sifra;
        this.naziv = naziv;
        this.cijena = cijena;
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

    // Apstraktna metoda: tijelo pišu podklase (svaka vraća svoju kategoriju).
    public abstract String kategorija();

    @Override
    public String toString() {
        return "Proizvod{sifra='" + sifra + "', naziv='" + naziv + "', cijena=" + cijena
                + ", kategorija=" + kategorija() + "}";
    }
}
