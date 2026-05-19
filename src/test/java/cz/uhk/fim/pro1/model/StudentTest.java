package cz.uhk.fim.pro1.model;

import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void usernameJeMalymiPismeny() {
        Student s = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ);
        // 5 znaku z prijmeni + 2 znaky jmena + 1
        assertEquals("frengda1", s.getUsername());
    }

    @Test
    void usernameOdstraniDiakritiku() {
        Student s = new Student("Marek", "Mrskoč", Osoba.Pohlavi.MUZ);
        // 'č' -> 'c', vsechno mala
        assertEquals("mrskoma1", s.getUsername());
    }

    @Test
    void usernameKratkePrijmeniNeshodi() {
        // prijmeni "Lyko" je kratsi nez 5 znaku - puvodni kod by spadl
        Student s = new Student("Petr", "Lyko", Osoba.Pohlavi.MUZ);
        assertEquals("lykope1", s.getUsername());
    }

    @Test
    void usernameKratkeJmenoNeshodi() {
        Student s = new Student("A", "Novak", Osoba.Pohlavi.MUZ);
        assertEquals("novaka1", s.getUsername());
    }

    @Test
    void zapisPredmetuFunguje() {
        Student s = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ);
        Predmet p = vyrobPredmet("PRO1");
        assertTrue(s.zapisPredmet(p));
        assertEquals(1, s.getZapsanePredmety().size());
    }

    @Test
    void stejnyPredmetNelzeZapsatDvakrat() {
        Student s = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ);
        Predmet p = vyrobPredmet("PRO1");
        assertTrue(s.zapisPredmet(p));
        assertFalse(s.zapisPredmet(p));
        assertEquals(1, s.getZapsanePredmety().size());
    }

    @Test
    void odepisVraciFalseKdyzPredmetNeniZapsany() {
        Student s = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ);
        Predmet p = vyrobPredmet("PRO1");
        assertFalse(s.odepisPredmet(p));
    }

    @Test
    void odepisFunguje() {
        Student s = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ);
        Predmet p = vyrobPredmet("PRO1");
        s.zapisPredmet(p);
        assertTrue(s.odepisPredmet(p));
        assertEquals(0, s.getZapsanePredmety().size());
    }

    @Test
    void csvRoundTrip() {
        HashMap<String, Predmet> predmety = new HashMap<>();
        Predmet p = vyrobPredmet("PRO1");
        predmety.put("PRO1", p);

        Student original = new Student("Daniel", "Frengl", Osoba.Pohlavi.MUZ,
                "daniel@uhk.cz", Fakulta.Obor.AI3, Fakulta.FormaStudia.PREZ);
        original.zapisPredmet(p);

        String csv = original.toCsvLine();
        Student nacteny = Student.fromCsvLine(csv, predmety);

        assertNotNull(nacteny);
        assertEquals(original.getUsername(), nacteny.getUsername());
        assertEquals(original.getEmail(), nacteny.getEmail());
        assertEquals(original.getObor(), nacteny.getObor());
        assertEquals(original.getFormaStudia(), nacteny.getFormaStudia());
        assertEquals(1, nacteny.getZapsanePredmety().size());
    }

    // pomocna metoda - vyrobi predmet z mapy podobne jako pri nacitani z CSV
    private static Predmet vyrobPredmet(String zkratka) {
        HashMap<String, String> mapa = new HashMap<>();
        mapa.put("zkratka", zkratka);
        mapa.put("katedra", "KIKM");
        mapa.put("nazev", "Test predmet " + zkratka);
        mapa.put("kreditu", "5");
        mapa.put("doporucenyRocnik", "1");
        mapa.put("doporucenySemestr", "LS");
        mapa.put("rozsah", "2+2+0");
        mapa.put("typZk", "Zk");
        return new Predmet(mapa);
    }
}
