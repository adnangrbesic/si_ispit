public class PrehrambeniProizvod extends Proizvod implements Oznacivo {

    private String rokTrajanja;

    // super(...) prosljeđuje zajedničke podatke u roditeljsku klasu Proizvod.
    public PrehrambeniProizvod(String sifra, String naziv, double cijena, int kolicinaNaStanju, String rokTrajanja) {
        super(sifra, naziv, cijena, kolicinaNaStanju);
        this.rokTrajanja = rokTrajanja;
    }

    public String getRokTrajanja() {
        return rokTrajanja;
    }

    public void setRokTrajanja(String rokTrajanja) {
        this.rokTrajanja = rokTrajanja;
    }

    @Override
    public String kategorija() {
        return "Prehrambeni";
    }

    // Oznaka prati zadati format: PREH-šifra-rokTrajanja
    @Override
    public String oznaka() {
        return "PREH-" + getSifra() + "-" + rokTrajanja;
    }

    @Override
    public String toString() {
        return super.toString() + ", rokTrajanja='" + rokTrajanja + "'";
    }
}
