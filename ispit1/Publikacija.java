// Apstraktna klasa: ne možemo napraviti objekat s "new Publikacija()",
// ona je šablon koji druge klase nasljeđuju i nadograđuju.
public abstract class Publikacija {

    private String naslov;
    private int godinaIzdanja;

    // Konstruktor koji podklase pozivaju pomoću super(...)
    public Publikacija(String naslov, int godinaIzdanja) {
        this.naslov = naslov;
        this.godinaIzdanja = godinaIzdanja;
    }

    public String getNaslov() {
        return naslov;
    }

    public int getGodinaIzdanja() {
        return godinaIzdanja;
    }

    @Override
    public String toString() {
        return "Publikacija{naslov='" + naslov + "', godinaIzdanja=" + godinaIzdanja + "}";
    }
}
