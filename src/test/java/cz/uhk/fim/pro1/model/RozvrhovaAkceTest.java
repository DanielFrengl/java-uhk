package cz.uhk.fim.pro1.model;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class RozvrhovaAkceTest {

    private Predmet predmet() {
        HashMap<String, String> mapa = new HashMap<>();
        mapa.put("zkratka", "PRO1");
        mapa.put("katedra", "KIKM");
        mapa.put("nazev", "Programovani I");
        mapa.put("kreditu", "5");
        mapa.put("doporucenyRocnik", "1");
        mapa.put("doporucenySemestr", "LS");
        mapa.put("rozsah", "2+2+0");
        mapa.put("typZk", "Zk");
        return new Predmet(mapa);
    }

    private RozvrhovaAkce akce(int kapacita) {
        return new RozvrhovaAkce(
                RozvrhovaAkce.TypAkce.cviceni,
                Den.Po,
                LocalTime.of(8, 0),
                LocalTime.of(10, 0),
                predmet(),
                null,
                null,
                kapacita
        );
    }

    @Test
    void studentaLzePridat() {
        RozvrhovaAkce a = akce(3);
        Student s = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ);
        assertTrue(a.pridatStudenta(s));
        assertEquals(1, a.prihlaseno());
    }

    @Test
    void stejnyStudentNelzePridatDvakrat() {
        RozvrhovaAkce a = akce(3);
        Student s = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ);
        a.pridatStudenta(s);
        assertFalse(a.pridatStudenta(s));
        assertEquals(1, a.prihlaseno());
    }

    @Test
    void neprekrociKapacitu() {
        RozvrhovaAkce a = akce(2);
        a.pridatStudenta(new Student("A", "Aaaaa", Osoba.Pohlavi.MUZ));
        a.pridatStudenta(new Student("B", "Bbbbb", Osoba.Pohlavi.MUZ));
        // tretiho uz to neprida
        assertFalse(a.pridatStudenta(new Student("C", "Ccccc", Osoba.Pohlavi.MUZ)));
        assertEquals(2, a.prihlaseno());
    }

    @Test
    void odebraniFunguje() {
        RozvrhovaAkce a = akce(3);
        Student s = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ);
        a.pridatStudenta(s);
        assertTrue(a.odebratStudenta(s));
        assertEquals(0, a.prihlaseno());
    }
}
