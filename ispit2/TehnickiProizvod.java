public class TehnickiProizvod extends Proizvod implements Oznacivo {

    private int garancijaMjeseci;

    // super(...) prosljeđuje zajedničke podatke u roditeljsku klasu Proizvod.
    public TehnickiProizvod(String sifra, String naziv, double cijena, int kolicinaNaStanju, int garancijaMjeseci) {
        super(sifra, naziv, cijena, kolicinaNaStanju);
        this.garancijaMjeseci = garancijaMjeseci;
    }

    public int getGarancijaMjeseci() {
        return garancijaMjeseci;
    }

    public void setGarancijaMjeseci(int garancijaMjeseci) {
        this.garancijaMjeseci = garancijaMjeseci;
    }

    @Override
    public String kategorija() {
        return "Tehnički";
    }

    // Oznaka prati zadati format: TEH-šifra-garancijaMjeseci
    @Override
    public String oznaka() {
        return "TEH-" + getSifra() + "-" + garancijaMjeseci;
    }

    @Override
    public String toString() {
        return super.toString() + ", garancijaMjeseci=" + garancijaMjeseci;
    }
}
