package pl.zajecia.dodawaniemg;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class DodawanieMgApplicationTest {

    @Test
    void dodawanie_powinno_dzialac() {
        DodawanieMgApplication app = new DodawanieMgApplication();

        assertEquals(10, app.dodawanie(5, 5));
    }
}