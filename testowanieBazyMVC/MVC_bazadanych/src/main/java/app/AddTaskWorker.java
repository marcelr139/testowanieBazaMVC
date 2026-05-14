package app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AddTaskWorker extends SwingWorker<Boolean, Void> {
    private final String tytul;
    private final String opis;
    private final JLabel lblStatus;
    private final JButton btnWczytaj;
    private final DefaultTableModel model;
    private final BazaDanych db;

    public AddTaskWorker(String tytul, String opis, JLabel lblStatus, JButton btnWczytaj, DefaultTableModel model, BazaDanych db) {
        this.tytul = tytul;
        this.opis = opis;
        this.lblStatus = lblStatus;
        this.btnWczytaj = btnWczytaj;
        this.model = model;
        this.db = db;
    }

    @Override
    protected Boolean doInBackground() throws Exception {
        Task t = new Task(0, tytul, opis, false);
        if (!t.czyTytulJestPoprawny()) {
            throw new IllegalArgumentException("Niepoprawny tytuł.");
        }
        return db.dodaj(tytul, opis);
    }

    @Override
    protected void done() {
        try {
            if (get()) {
                lblStatus.setText("Dodano zadanie.");
                btnWczytaj.setEnabled(false);
                new LoadTasksWorker(lblStatus, btnWczytaj, model, db).execute();
            } else {
                lblStatus.setText("Błąd połączenia.");
            }
        } catch (Exception e) {
            lblStatus.setText("Błąd połączenia.");
            e.printStackTrace();
        }
    }
}
