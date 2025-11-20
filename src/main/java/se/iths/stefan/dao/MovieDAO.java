package se.iths.stefan.dao;

import javax.swing.text.Document;
import java.util.List;

public interface MovieDAO {
    void insert(String title, int year);

    List<Document> findAll();

    Document findByTitle(String title);

    void updateMovie(int input);

    void deleteMovie(String title);
}
