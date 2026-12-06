// Konkretan tip kursa: nasljeđuje Kurs i dodaje svoj atribut programskiJezik.
public class ProgramerskiKurs extends Kurs {

    private String programskiJezik;

    public ProgramerskiKurs(String id, String naziv, double cijena, String programskiJezik) {
        super(id, naziv, cijena);
        this.programskiJezik = programskiJezik;
    }

    public String getProgramskiJezik() {
        return programskiJezik;
    }

    public void setProgramskiJezik(String programskiJezik) {
        this.programskiJezik = programskiJezik;
    }

    @Override
    public String tipKursa() {
        return "Programerski";
    }

    @Override
    public String toString() {
        return super.toString() + ", programskiJezik='" + programskiJezik + "'";
    }
}
