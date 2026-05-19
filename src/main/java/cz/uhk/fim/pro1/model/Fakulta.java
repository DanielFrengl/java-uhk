package cz.uhk.fim.pro1.model;

import cz.uhk.fim.pro1.fileOperations.CsvOperations;

import java.util.HashMap;

public class Fakulta {
    String nazev;
    String zkratka;

    public Fakulta(String nazev, String zkratka) {
        this.nazev = nazev;
        this.zkratka = zkratka;
        studenti = new HashMap<>();
        ucitele = new HashMap<>();
        predmety = new HashMap<>();
        ucebny = new HashMap<>();

    }

    public void pridejStudenty(){
        Student s1 = new Student("Jakub", "Dolének", Osoba.Pohlavi.MUZ, "jakub.dolenek@uhk.cz", Obor.AI3, FormaStudia.PREZ);
        studenti.put(s1.getUsername(), s1);
        Student s2 = new Student("Marek", "Mrskoč", Osoba.Pohlavi.MUZ, "marek.mrskoc@uhk.cz", Obor.AI3, FormaStudia.PREZ);
        studenti.put(s2.getUsername(), s2);
    }

    public boolean pridejStudenta(Student s) {
        if (s == null || s.getUsername() == null) return false;
        if (studenti.containsKey(s.getUsername())) return false;
        studenti.put(s.getUsername(), s);
        return true;
    }

    public void load() {
        CsvOperations.loadPredmetyMap("predmety.csv", this.predmety);
//        CsvOperations.loadUcitele("ucitele.csv", this.ucitele);
        CsvOperations.loadUciteleMap("ucitele.csv", this.ucitele);
//        CsvOperations.loadUcebny("mistnosti.csv", this.ucebny);
        CsvOperations.loadUcebnyMap("mistnosti.csv", this.ucebny);
    }

    public void ulozStudenty(String soubor) {
        CsvOperations.saveStudenti(soubor, this.studenti);
    }

    public void nactiStudenty(String soubor) {
        CsvOperations.loadStudenti(soubor, this.studenti, this.predmety);
    }

    public HashMap<String, Student> getStudenti() { return studenti; }
    public HashMap<Integer, Ucitel> getUcitele() { return ucitele; }
    public HashMap<String, Predmet> getPredmety() { return predmety; }
    public HashMap<String, Ucebna> getUcebny() { return ucebny; }

    HashMap<String,Student> studenti;
    HashMap<Integer,Ucitel> ucitele;
    HashMap<String,Predmet> predmety;
    HashMap<String,Ucebna> ucebny;

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        b.append("Nazev: ").append(nazev).append("\n");
        b.append("Zkratka: ").append(zkratka).append("\n");
        b.append("Studenti: ").append(studenti).append("\n");
        b.append("Ucitele: ").append(ucitele.values()).append("\n");
        b.append("Predmet: ").append(predmety.values()).append("\n");
        b.append("Ucebna: ").append(ucebny.values()).append("\n");

        return b.toString();
    }

    public enum Obor {
        AI2, AI3, IM2, IM3, EAM, ISB3;
    }

    public enum Semestr {
        ZS, LS;
    }

    public enum FormaStudia {
        PREZ, KOMB;
    }
}
