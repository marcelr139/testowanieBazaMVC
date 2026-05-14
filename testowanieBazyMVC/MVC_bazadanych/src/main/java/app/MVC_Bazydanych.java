package app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class MVC_Bazydanych {

    public static void main(String[] args) {
        initDb();
        BazaDanych db = new PolaczenieZBaza();

        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Task Manager");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setSize(600, 400);

            DefaultTableModel m = new DefaultTableModel(new Object[]{"ID", "Tytuł", "Opis", "Wykonane"}, 0);
            JTable tabela = new JTable(m);

            JButton bWczytaj = new JButton("Wczytaj Zadania");
            JButton bDodaj = new JButton("Dodaj Zadanie");
            JLabel s = new JLabel("Status: Gotowy");

            bWczytaj.addActionListener(e -> {
                s.setText("Ładowanie danych... Proszę czekać.");
                bWczytaj.setEnabled(false);
                new LoadTasksWorker(s, bWczytaj, m, db).execute();
            });

            bDodaj.addActionListener(e -> {
                String t = JOptionPane.showInputDialog(f, "Tytuł zadania:");
                String o = JOptionPane.showInputDialog(f, "Opis zadania:");
                if (t != null && o != null) {
                    new AddTaskWorker(t, o, s, bWczytaj, m, db).execute();
                }
            });

            JPanel p = new JPanel();
            p.add(bWczytaj);
            p.add(bDodaj);

            f.add(new JScrollPane(tabela), BorderLayout.CENTER);
            f.add(p, BorderLayout.NORTH);
            f.add(s, BorderLayout.SOUTH);

            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }

    private static void initDb() {
        String url = "jdbc:mysql://localhost:3306/";
        try (Connection c = DriverManager.getConnection(url, "root", "");
             Statement st = c.createStatement()) {
            st.execute("CREATE DATABASE IF NOT EXISTS task_manager");
            st.execute("USE task_manager");
            st.execute("CREATE TABLE IF NOT EXISTS tasks (id INT AUTO_INCREMENT PRIMARY KEY, title VARCHAR(255) NOT NULL, description TEXT, is_done TINYINT(1) NOT NULL)");
        } catch (Exception e) {
            System.err.println("Problem z inicjalizacja bazy: " + e.getMessage());
        }
    }
}
