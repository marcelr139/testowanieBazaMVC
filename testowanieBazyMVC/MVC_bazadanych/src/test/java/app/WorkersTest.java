package app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WorkersTest {

    @Mock
    private BazaDanych mockDb;

    private JLabel lbl;
    private JButton btn;
    private DefaultTableModel model;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        lbl = new JLabel();
        btn = new JButton();
        model = new DefaultTableModel();
    }

    @Test
    void dodanieZadania() throws Exception {
        when(mockDb.dodaj("Test", "Opis")).thenReturn(true);

        AddTaskWorker w = new AddTaskWorker("Test", "Opis", lbl, btn, model, mockDb);
        boolean res = w.doInBackground();

        assertTrue(res);
        verify(mockDb, times(1)).dodaj("Test", "Opis");
    }

    @Test
    void bladPolaczenia() throws Exception {
        when(mockDb.dodaj("Zle", "Opis")).thenReturn(false);

        AddTaskWorker w = new AddTaskWorker("Zle", "Opis", lbl, btn, model, mockDb);
        w.doInBackground();
        w.done();

        assertEquals("Błąd połączenia.", lbl.getText());
    }
}
