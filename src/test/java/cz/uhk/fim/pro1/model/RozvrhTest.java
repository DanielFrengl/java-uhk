package cz.uhk.fim.pro1.model;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class RozvrhTest {

    private Predmet vyrobPredmet() {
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

    private RozvrhovaAkce vyrobAkci(Den den, int hodOd, int hodDo) {
        return new RozvrhovaAkce(
                RozvrhovaAkce.TypAkce.cviceni,
                den,
                LocalTime.of(hodOd, 0),
                LocalTime.of(hodDo, 0),
                vyrobPredmet(),
                null,
                null,
                30
        );
    }

    @Test
    void pridaniNekolisniAkciFunguje() {
        Rozvrh r = new Rozvrh();
        // mezi akcemi je mezera (rozvrh ma typicky 10min prestavky)
        assertTrue(r.pridejAkci(vyrobAkci(Den.Po, 8, 10)));
        assertTrue(r.pridejAkci(vyrobAkci(Den.Po, 11, 13)));
        assertEquals(2, r.akceVDni(Den.Po).size());
    }

    @Test
    void kolidujiciAkceSeNepridaji() {
        Rozvrh r = new Rozvrh();
        assertTrue(r.pridejAkci(vyrobAkci(Den.Po, 8, 10)));
        // tahle prekryva (9-11)
        assertFalse(r.pridejAkci(vyrobAkci(Den.Po, 9, 11)));
        assertEquals(1, r.akceVDni(Den.Po).size());
    }

    @Test
    void akceVRuznychDnechSeNezablokuji() {
        Rozvrh r = new Rozvrh();
        assertTrue(r.pridejAkci(vyrobAkci(Den.Po, 8, 10)));
        assertTrue(r.pridejAkci(vyrobAkci(Den.St, 8, 10)));
        assertEquals(1, r.akceVDni(Den.Po).size());
        assertEquals(1, r.akceVDni(Den.St).size());
    }

    @Test
    void akceUprostredJsouSerazeneCasove() {
        Rozvrh r = new Rozvrh();
        // pridam nejprve odpoledne, pak rano - mely by byt serazene
        assertTrue(r.pridejAkci(vyrobAkci(Den.Po, 14, 16)));
        assertTrue(r.pridejAkci(vyrobAkci(Den.Po, 8, 10)));
        assertEquals(LocalTime.of(8, 0), r.akceVDni(Den.Po).get(0).casOd);
        assertEquals(LocalTime.of(14, 0), r.akceVDni(Den.Po).get(1).casOd);
    }
}
