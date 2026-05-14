package app;

import java.util.List;

public interface BazaDanych {
    List<Task> pobierzWszystkie() throws Exception;
    boolean dodaj(String tytul, String opis) throws Exception;
}
