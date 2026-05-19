package cz.uhk.fim.pro1.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import static cz.uhk.fim.pro1.stringOperations.stringOperations.removeDiacritics;

public class Student extends Osoba {

    Fakulta.Obor obor;
    Fakulta.FormaStudia formaStudia;
    int rok;

    List<Predmet> zapsanePredmety;
    Rozvrh rozvrh;

    //vysledky studia

    public Student(String jmeno, String prijmeni, Pohlavi pohlavi, String email, Fakulta.Obor obor, Fakulta.FormaStudia formaStudia) {
        super(jmeno, prijmeni, pohlavi, email);
        this.obor = obor;
        this.formaStudia = formaStudia;
        this.username = generateUsername(this);

        this.rozvrh = new Rozvrh();
        zapsanePredmety = new ArrayList<>();
    }

    public Student (String jmeno, String prijmeni, Pohlavi pohlavi) {
        super(jmeno,prijmeni,pohlavi);
        this.username = generateUsername(this);
        this.rozvrh = new Rozvrh();
        zapsanePredmety = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public String getJmeno() { return jmeno; }
    public String getPrijmeni() { return prijmeni; }
    public String getEmail() { return email; }
    public Pohlavi getPohlavi() { return pohlavi; }
    public Fakulta.Obor getObor() { return obor; }
    public Fakulta.FormaStudia getFormaStudia() { return formaStudia; }
    public List<Predmet> getZapsanePredmety() { return zapsanePredmety; }

    // Daniel Frengl

    //frengda1
    //0123401



    private String generateUsername(Student student) {
        // vezmu prvnich 5 znaku prijmeni + 2 znaky jmena, ale musim osetrit kratke retezce
        String prijmeni = student.prijmeni == null ? "" : student.prijmeni;
        String jmeno = student.jmeno == null ? "" : student.jmeno;

        prijmeni = removeDiacritics(prijmeni);
        jmeno = removeDiacritics(jmeno);

        // nepismenkove znaky pryc (pomlcky, mezery)
        prijmeni = prijmeni.replaceAll("[^A-Za-z]", "");
        jmeno = jmeno.replaceAll("[^A-Za-z]", "");

        int pLen = Math.min(5, prijmeni.length());
        int jLen = Math.min(2, jmeno.length());

        String username = prijmeni.substring(0, pLen) + jmeno.substring(0, jLen) + 1;
        return username.toLowerCase();
    }

    public boolean zapisPredmet(Predmet predmet) {
        if (predmet == null) return false;
        if (zapsanePredmety.contains(predmet)) return false;
        return zapsanePredmety.add(predmet);
    }

    public boolean odepisPredmet(Predmet predmet) {
        return zapsanePredmety.remove(predmet);
    }

    public String toCsvLine() {
        StringBuilder b = new StringBuilder();
        b.append(safe(username)).append(";");
        b.append(safe(jmeno)).append(";");
        b.append(safe(prijmeni)).append(";");
        b.append(safe(email)).append(";");
        b.append(pohlavi == null ? "NEUVEDENO" : pohlavi.name()).append(";");
        b.append(obor == null ? "" : obor.name()).append(";");
        b.append(formaStudia == null ? "" : formaStudia.name()).append(";");

        // zapsane predmety oddelene carkou
        StringBuilder zp = new StringBuilder();
        for (int i = 0; i < zapsanePredmety.size(); i++) {
            if (i > 0) zp.append(",");
            zp.append(zapsanePredmety.get(i).getZkratka());
        }
        b.append(zp);
        return b.toString();
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    public static Student fromCsvLine(String line, HashMap<String, Predmet> predmety) {
        // username;jmeno;prijmeni;email;pohlavi;obor;formaStudia;zapsanePredmety
        String[] parts = line.split(";", -1);
        if (parts.length < 7) return null;

        Pohlavi pohlavi;
        try {
            pohlavi = Pohlavi.valueOf(parts[4]);
        } catch (Exception e) {
            pohlavi = Pohlavi.NEUVEDENO;
        }

        Fakulta.Obor obor = null;
        if (!parts[5].isEmpty()) {
            try { obor = Fakulta.Obor.valueOf(parts[5]); } catch (Exception e) { /* ignoruj */ }
        }
        Fakulta.FormaStudia fs = null;
        if (!parts[6].isEmpty()) {
            try { fs = Fakulta.FormaStudia.valueOf(parts[6]); } catch (Exception e) { /* ignoruj */ }
        }

        Student s;
        if (obor != null && fs != null) {
            s = new Student(parts[1], parts[2], pohlavi, parts[3], obor, fs);
        } else {
            s = new Student(parts[1], parts[2], pohlavi);
            s.email = parts[3];
        }
        // pouzij username ze souboru, abychom prepsali ten generovany
        if (!parts[0].isEmpty()) s.username = parts[0];

        if (parts.length >= 8 && !parts[7].isEmpty() && predmety != null) {
            for (String zkr : parts[7].split(",")) {
                Predmet p = predmety.get(zkr);
                if (p != null) s.zapisPredmet(p);
            }
        }
        return s;
    }

    @Override
    public String toString() {
        return username + " (" + jmeno + " " + prijmeni + ", " + obor + ")";
    }
}
