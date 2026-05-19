package cz.uhk.fim.pro1;

import cz.uhk.fim.pro1.model.Fakulta;
import cz.uhk.fim.pro1.model.Osoba;
import cz.uhk.fim.pro1.model.Predmet;
import cz.uhk.fim.pro1.model.Student;

import java.util.Scanner;

import static cz.uhk.fim.pro1.stringOperations.stringOperations.jeEmail;
import static cz.uhk.fim.pro1.stringOperations.stringOperations.jeNeprazdne;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final String STUDENTI_SOUBOR = "studenti.csv";

    public static void main(String[] args) {
        System.out.println("Vitejte na FIM!");

//        List<String> list = new ArrayList<>();
//        Arrays.asList(Semestr.values()).forEach((s) -> { list.add(s.toString()); });

        Fakulta f = new Fakulta("Fakulta informatiky a managementu", "FIM");
        f.load();
        f.pridejStudenty();
        // pokud uz nejaky soubor existuje, zkusime ho nacist (privita zpet ulozene studenty)
        f.nactiStudenty(STUDENTI_SOUBOR);

        Scanner sc = new Scanner(System.in);
        boolean bezi = true;
        while (bezi) {
            vypisMenu();
            String volba = sc.nextLine().trim();
            switch (volba) {
                case "1": vypisStudenty(f); break;
                case "2": vypisPredmety(f); break;
                case "3": zapisPredmet(f, sc); break;
                case "4": odepisPredmet(f, sc); break;
                case "5": vypisZapsanePredmety(f, sc); break;
                case "6": pridejStudenta(f, sc); break;
                case "7": f.ulozStudenty(STUDENTI_SOUBOR); System.out.println("Ulozeno do " + STUDENTI_SOUBOR); break;
                case "8": f.nactiStudenty(STUDENTI_SOUBOR); System.out.println("Nacteno z " + STUDENTI_SOUBOR); break;
                case "9": System.out.println(f); break;
                case "0": bezi = false; break;
                default: System.out.println("Neznama volba.");
            }
        }
        System.out.println("Konec.");
    }

    private static void vypisMenu() {
        System.out.println();
        System.out.println("=== STAG2026 ===");
        System.out.println("1. Vypsat studenty");
        System.out.println("2. Vypsat predmety");
        System.out.println("3. Zapsat predmet studentovi");
        System.out.println("4. Odepsat predmet studentovi");
        System.out.println("5. Vypsat zapsane predmety studenta");
        System.out.println("6. Pridat noveho studenta");
        System.out.println("7. Ulozit studenty");
        System.out.println("8. Nacist studenty");
        System.out.println("9. Vypsat celou fakultu");
        System.out.println("0. Konec");
        System.out.print("Volba: ");
    }

    private static void vypisStudenty(Fakulta f) {
        if (f.getStudenti().isEmpty()) {
            System.out.println("Zadni studenti.");
            return;
        }
        for (Student s : f.getStudenti().values()) {
            System.out.println(" - " + s);
        }
    }

    private static void vypisPredmety(Fakulta f) {
        if (f.getPredmety().isEmpty()) {
            System.out.println("Zadne predmety.");
            return;
        }
        for (Predmet p : f.getPredmety().values()) {
            System.out.println(" - " + p);
        }
    }

    private static Student vyberStudenta(Fakulta f, Scanner sc) {
        if (f.getStudenti().isEmpty()) {
            System.out.println("Zadni studenti k vyberu.");
            return null;
        }
        System.out.print("Username studenta: ");
        String u = sc.nextLine().trim();
        Student s = f.getStudenti().get(u);
        if (s == null) {
            System.out.println("Student s usernamem '" + u + "' nenalezen.");
        }
        return s;
    }

    private static Predmet vyberPredmet(Fakulta f, Scanner sc) {
        if (f.getPredmety().isEmpty()) {
            System.out.println("Zadne predmety k vyberu.");
            return null;
        }
        System.out.print("Zkratka predmetu: ");
        String z = sc.nextLine().trim().toUpperCase();
        Predmet p = f.getPredmety().get(z);
        if (p == null) {
            System.out.println("Predmet '" + z + "' nenalezen.");
        }
        return p;
    }

    private static void zapisPredmet(Fakulta f, Scanner sc) {
        Student s = vyberStudenta(f, sc);
        if (s == null) return;
        Predmet p = vyberPredmet(f, sc);
        if (p == null) return;
        if (s.zapisPredmet(p)) {
            System.out.println("Zapsano: " + p.getZkratka() + " -> " + s.getUsername());
        } else {
            System.out.println("Nelze zapsat (uz zapsany?).");
        }
    }

    private static void odepisPredmet(Fakulta f, Scanner sc) {
        Student s = vyberStudenta(f, sc);
        if (s == null) return;
        Predmet p = vyberPredmet(f, sc);
        if (p == null) return;
        if (s.odepisPredmet(p)) {
            System.out.println("Odepsano: " + p.getZkratka() + " <- " + s.getUsername());
        } else {
            System.out.println("Student tento predmet zapsany nemel.");
        }
    }

    private static void vypisZapsanePredmety(Fakulta f, Scanner sc) {
        Student s = vyberStudenta(f, sc);
        if (s == null) return;
        if (s.getZapsanePredmety().isEmpty()) {
            System.out.println(s.getUsername() + " nema zadne zapsane predmety.");
            return;
        }
        System.out.println("Zapsane predmety pro " + s.getUsername() + ":");
        for (Predmet p : s.getZapsanePredmety()) {
            System.out.println(" - " + p);
        }
    }

    private static void pridejStudenta(Fakulta f, Scanner sc) {
        String jmeno = ptejSe(sc, "Jmeno: ", true);
        String prijmeni = ptejSe(sc, "Prijmeni: ", true);

        String email;
        while (true) {
            email = ptejSe(sc, "Email: ", false);
            if (email.isEmpty() || jeEmail(email)) break;
            System.out.println("Neplatny email, zkus znova (nebo prazdne).");
        }

        Osoba.Pohlavi pohlavi = Osoba.Pohlavi.NEUVEDENO;
        String ph = ptejSe(sc, "Pohlavi (MUZ/ZENA/NEUVEDENO): ", false).toUpperCase();
        if (!ph.isEmpty()) {
            try { pohlavi = Osoba.Pohlavi.valueOf(ph); } catch (Exception e) {
                System.out.println("Neznam pohlavi, davam NEUVEDENO.");
            }
        }

        Fakulta.Obor obor = null;
        String ob = ptejSe(sc, "Obor (AI2/AI3/IM2/IM3/EAM/ISB3): ", false).toUpperCase();
        if (!ob.isEmpty()) {
            try { obor = Fakulta.Obor.valueOf(ob); } catch (Exception e) {
                System.out.println("Neznam obor, nechavam prazdny.");
            }
        }

        Fakulta.FormaStudia fs = null;
        String fst = ptejSe(sc, "Forma studia (PREZ/KOMB): ", false).toUpperCase();
        if (!fst.isEmpty()) {
            try { fs = Fakulta.FormaStudia.valueOf(fst); } catch (Exception e) {
                System.out.println("Neznama forma, nechavam prazdne.");
            }
        }

        Student s;
        if (obor != null && fs != null) {
            s = new Student(jmeno, prijmeni, pohlavi, email.isEmpty() ? null : email, obor, fs);
        } else {
            s = new Student(jmeno, prijmeni, pohlavi);
        }

        if (f.pridejStudenta(s)) {
            System.out.println("Pridan student: " + s);
        } else {
            System.out.println("Student s usernamem " + s.getUsername() + " uz existuje.");
        }
    }

    private static String ptejSe(Scanner sc, String dotaz, boolean povinne) {
        while (true) {
            System.out.print(dotaz);
            String r = sc.nextLine().trim();
            if (!povinne || jeNeprazdne(r)) return r;
            System.out.println("Musis neco napsat.");
        }
    }
}
