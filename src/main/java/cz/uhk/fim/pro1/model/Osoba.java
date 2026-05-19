package cz.uhk.fim.pro1.model;

public class Osoba {
    protected String jmeno;
    protected String prijmeni;
    protected String username;
    protected int id;
    protected String email;

    public enum Pohlavi {MUZ, ZENA, NEUVEDENO;}
    Pohlavi pohlavi;

    public Osoba(String jmeno, String prijmeni, Pohlavi pohlavi) {
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
        this.pohlavi = pohlavi;
    }

    public Osoba(String jmeno, String prijmeni, Pohlavi pohlavi, String email) {
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
        this.pohlavi = pohlavi;
        this.email = email;
    }

    public int getId() {
        return id;
    }

}
