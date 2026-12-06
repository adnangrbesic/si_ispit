import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Udžbenik u1 = new Udžbenik("Matematika 1", 2015, "Matematika");
        Udžbenik u2 = new Udžbenik("Fizika 2", 2020, "Fizika");
        Udžbenik u3 = new Udžbenik("Programiranje u Javi", 2023, "Informatika");
        Udžbenik u4 = new Udžbenik("Elektrotehnika", 2018, "Elektrotehnika");

        Magazin m1 = new Magazin("Auto magazin", 2021, "Auto Press");
        Magazin m2 = new Magazin("IT svijet", 2022, "Auto Press");
        Magazin m3 = new Magazin("Nauka danas", 2019, "Nauka");

        // POLIMORFIZAM: Udžbenik se čuva u promjenljivoj tipa Iznajmljivanje,
        // a pri pozivu se koristi implementacija iz klase Udžbenik.
        Iznajmljivanje pozajmica = u1;
        pozajmica.iznajmiKnjigu();
        pozajmica.vratiKnjigu();

        Magazin m4 = m2;
        m4.iznajmiKnjigu();

        List<Udžbenik> udzbenici = new ArrayList<>();
        udzbenici.add(u1);
        udzbenici.add(u2);
        udzbenici.add(u3);
        udzbenici.add(u4);

        List<Magazin> magazini = new ArrayList<>();
        magazini.add(m1);
        magazini.add(m2);
        magazini.add(m3);

        System.out.println("Prosječna godina izdanja udžbenika: "
                + Udžbenik.prosjecanBrojGodinaIzdavanja(udzbenici));

        System.out.println("Broj udžbenika izdanih nakon 2018. godine: "
                + Udžbenik.brojUdžbenikaIzdanihNakon(udzbenici, 2018));

        System.out.println("Magazini izdavača 'Auto Press':");
        for (Magazin magazin : Magazin.magaziniOdIzdavaca(magazini, "Auto Press")) {
            System.out.println(" - " + magazin);
        }
    }
}
