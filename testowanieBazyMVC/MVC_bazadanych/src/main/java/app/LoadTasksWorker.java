package app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class LoadTasksWorker extends SwingWorker<List<Task>, Void> {
    private final JLabel lblStatus;
    private final JButton btnWczytaj;
    private final DefaultTableModel model;
    private final BazaDanych db;

    public LoadTasksWorker(JLabel lblStatus, JButton btnWczytaj, DefaultTableModel model, BazaDanych db) {
        this.lblStatus = lblStatus;
        this.btnWczytaj = btnWczytaj;
        this.model = model;
        this.db = db;
    }

    @Override
    protected List<Task> doInBackground() throws Exception {
        Thread.sleep(4000);
        return db.pobierzWszystkie();
    }

    @Override
    protected void done() {
        try {
            List<Task> dane = get();
            model.setRowCount(0);

            for (Task t : dane) {
                model.addRow(new Object[]{t.id, t.title, t.description, t.isDone});
            }
            lblStatus.setText("Gotowe. Wczytano " + dane.size() + " zadań.");
        } catch (Exception e) {
            lblStatus.setText("Błąd połączenia.");
            e.printStackTrace();
        } finally {
            btnWczytaj.setEnabled(true);
        }
    }
}
