package cz.uhk.fim.pro1.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RozvrhovaAkce {
    public enum TypAkce {prednaska,cviceni;}
    TypAkce typAkce;

    LocalTime casOd;
    LocalTime casDo;
    Den den;

    Predmet predmet;
    Ucebna ucebna;
    int kapacita;
    Ucitel ucitel;
    List<Student>  studenti;

    public RozvrhovaAkce(TypAkce typAkce, LocalTime casOd, LocalTime casDo, Predmet predmet, Ucebna ucebna, Ucitel ucitel) {
        assert casOd.isBefore(casDo);

        this.typAkce = typAkce;
        this.casOd = casOd;
        this.casDo = casDo;
        this.predmet = predmet;
        this.ucebna = ucebna;
        this.ucitel = ucitel;
        this.studenti = new ArrayList<>();
    }

    public int prihlaseno() {
        return studenti.size();
    }

    private boolean lzeZapsat(Student student) {
        return !studenti.contains(student) && studenti.size() < this.kapacita;
    }

    public boolean pridatStudenta(Student student) {
        if (lzeZapsat(student))
            return studenti.add(student);
        return false;
    }

    @Override
    public String toString() {
        return predmet.zkratka + ", " + typAkce + ", " + ucebna.zkratka + ", " + ucitel;

    }

}
