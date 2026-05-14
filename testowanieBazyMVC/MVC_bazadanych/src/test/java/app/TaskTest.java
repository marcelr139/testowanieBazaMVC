package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void tytulOk() {
        Task t = new Task(1, "Zrob projekt", "Java swing", false);
        assertTrue(t.czyTytulJestPoprawny());
    }

    @Test
    void tytulZaKrotki() {
        Task t = new Task(1, "X", "Krotki tytul", false);
        assertFalse(t.czyTytulJestPoprawny());
    }

    @Test
    void tytulPusty() {
        Task t = new Task(1, null, "brak", false);
        assertFalse(t.czyTytulJestPoprawny());
    }
}
