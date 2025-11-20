package se.iths.stefan.Model;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import se.iths.stefan.dao.MovieDAO;
import se.iths.stefan.dao.MovieDAOMongo;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Model {
    static String connectionString = "mongodb+srv://steffeandres:steffe05@movie.c3ilfhv.mongodb.net/?appName=Movie";
    Scanner scanner = new Scanner(System.in);

    public void run() {

        try (MongoClient client = MongoClients.create(connectionString)) {
            MongoDatabase db = client.getDatabase("Movie");
            MongoCollection<Document> collection = db.getCollection("movies");
            MovieDAO movieDAO = new MovieDAOMongo(collection);

            boolean isRunning = true;


            while (isRunning)
                try {


                    System.out.println("""
                            Please select an option!
                            1. Insert a movie
                            2. List all movies
                            3. Find movie by title
                            4. Update movie
                            5. Delete movie
                            6. Exit""");
                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1 -> {
                            System.out.println("Please put in a title: ");
                            String title = scanner.nextLine();
                            System.out.println("What year did it come out: ");
                            int year = scanner.nextInt();
                            movieDAO.insert(title, year);
                        }
                        case 2 -> movieDAO.findAll();
                        case 3 -> {
                            System.out.println("Please put in a title: ");
                            String title = scanner.nextLine();
                            movieDAO.findByTitle(title);
                        }
                        case 4 -> {
                            System.out.println("""
                                    Please choose an option
                                    1. Update Year
                                    2. Update title
                                    3. Update title and year
                                    4. Exit
                                    """);
                            int input = scanner.nextInt();
                            scanner.nextLine();
                            movieDAO.updateMovie(input);
                        }
                        case 5 -> {
                            System.out.println("Please put in the title for the movie you want to delete");
                            String title = scanner.nextLine();
                            movieDAO.deleteMovie(title);

                        }
                        case 6 -> isRunning = false;

                        default -> System.out.println("Please put in an integer between 1-5");
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Sorry you have to put in a int!");
                    scanner.nextLine();
                }


        }
    }
}
