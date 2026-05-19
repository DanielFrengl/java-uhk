package cz.uhk.fim.pro1.model;

import java.util.HashMap;

public class Ucitel extends Osoba {
    String katedra;
//    String pozice;
//vyucovanePredmety
//rozvrh

    String zkrBudovy;
    String cisloMistnosti;
    String telefon;

    public Ucitel(String jmeno, String prijmeni, Pohlavi pohlavi) {
        super(jmeno, prijmeni, pohlavi);
    }

    public Ucitel(String jmeno, String prijmeni, String email) {
        super(jmeno, prijmeni, Pohlavi.NEUVEDENO, email);
    }

    public static Ucitel fromHashMap(HashMap<String,String> mapa) {
        Ucitel ucitel = new Ucitel(mapa.get("jmeno"), mapa.get("prijmeni"), mapa.get("email"));

        ucitel.id = Integer.parseInt(mapa.get("ucitIdno"));
        ucitel.katedra = mapa.get("katedra");
        ucitel.telefon = mapa.get("telefon");
//        ucitel.zkrBudovy = buffer[14];
//        ucitel.cisloMistnosti = buffer[15];

        return ucitel;
    }

    @Override
    public String toString() {
        return "id: " + id + " " + jmeno + " " + prijmeni + " " + katedra + " " + telefon;
    }
}
