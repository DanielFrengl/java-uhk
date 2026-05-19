package cz.uhk.fim.pro1.stringOperations;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringOperationsTest {

    @Test
    void odstraniDiakritikuZCeskychPismen() {
        assertEquals("Prilis zlutoucky kun upel dabelske ody",
                stringOperations.removeDiacritics("Příliš žluťoučký kůň úpěl ďábelské ódy"));
    }

    @Test
    void prazdnyRetezecVraciPrazdny() {
        assertEquals("", stringOperations.removeDiacritics(""));
    }

    @Test
    void nullVraciNull() {
        assertNull(stringOperations.removeDiacritics(null));
    }

    @Test
    void emailPlatny() {
        assertTrue(stringOperations.jeEmail("daniel.frengl@uhk.cz"));
    }

    @Test
    void emailNeplatny() {
        assertFalse(stringOperations.jeEmail("tohle neni email"));
        assertFalse(stringOperations.jeEmail("a@b"));
        assertFalse(stringOperations.jeEmail(null));
    }

    @Test
    void neprazdneVraciFalsePriPrazdnemRetezci() {
        assertFalse(stringOperations.jeNeprazdne(""));
        assertFalse(stringOperations.jeNeprazdne("   "));
        assertFalse(stringOperations.jeNeprazdne(null));
        assertTrue(stringOperations.jeNeprazdne("ahoj"));
    }
}
