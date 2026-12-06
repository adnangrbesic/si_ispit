// Konkretan tip kursa: nasljeđuje Kurs i dodaje svoj atribut nivoTezine.
public class JezickiKurs extends Kurs {

    private String nivoTezine;

    public JezickiKurs(String id, String naziv, double cijena, String nivoTezine) {
        super(id, naziv, cijena);
        this.nivoTezine = nivoTezine;
    }

    public String getNivoTezine() {
        return nivoTezine;
    }

    public void setNivoTezine(String nivoTezine) {
        this.nivoTezine = nivoTezine;
    }

    @Override
    public String tipKursa() {
        return "Jezicki";
    }

    @Override
    public String toString() {
        return super.toString() + ", nivoTezine='" + nivoTezine + "'";
    }
}
