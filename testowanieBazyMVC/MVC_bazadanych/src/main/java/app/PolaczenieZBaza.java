package app;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PolaczenieZBaza implements BazaDanych {
    private final String url = "jdbc:mysql://localhost:3306/task_manager";

    @Override
    public List<Task> pobierzWszystkie() throws Exception {
        List<Task> lista = new ArrayList<>();

        try (Connection c = DriverManager.getConnection(url, "root", "");
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM tasks")) {

            while (rs.next()) {
                lista.add(new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getBoolean("is_done")
                ));
            }
        }
        return lista;
    }

    @Override
    public boolean dodaj(String tytul, String opis) throws Exception {
        String sql = "INSERT INTO tasks (title, description, is_done) VALUES (?, ?, 0)";

        try (Connection c = DriverManager.getConnection(url, "root", "");
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, tytul);
            ps.setString(2, opis);
            return ps.executeUpdate() > 0;
        }
    }
}
