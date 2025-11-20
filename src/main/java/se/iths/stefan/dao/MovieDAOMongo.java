package se.iths.stefan.dao;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.BsonValue;
import org.bson.conversions.Bson;
import se.iths.stefan.Model.Model;

import javax.swing.text.Document;
import java.util.List;
import java.util.Scanner;

public class MovieDAOMongo implements MovieDAO {
    private final MongoCollection<org.bson.Document> collection;
    Model model = new Model();
    Scanner scanner = new Scanner(System.in);


    public MovieDAOMongo(MongoCollection<org.bson.Document> collection) {
        this.collection = collection;
    }

    public void updateMovie(int input) {


        switch (input) {
            case 1 -> {
                System.out.print("Please select a title: ");
                String title = scanner.nextLine();

                Bson filter = Filters.eq("title", title);

                System.out.print("Please select what year to update to: ");
                int newYear = scanner.nextInt();
                Bson update = Updates.set("year", newYear);

                UpdateResult result = collection.updateOne(filter, update);

                if (result.wasAcknowledged()) {
                    System.out.println("Antal dokument uppdaterade: " + result.getModifiedCount());
                } else {
                    System.out.println("Uppdateringen bekräftades inte av servern.");
                }
            }
            case 2 -> {
                System.out.print("Please select a title: ");
                String title = scanner.nextLine();

                Bson filter = Filters.eq("title", title);

                System.out.print("Please select the updated title: ");
                String newTitle = scanner.nextLine();

                Bson update = Updates.set("title", newTitle);

                UpdateResult result = collection.updateOne(filter, update);

                if (result.wasAcknowledged()) {
                    System.out.println("Antal dokument uppdaterade: " + result.getModifiedCount());
                } else {
                    System.out.println("Uppdateringen bekräftades inte av servern.");
                }
            }
            case 3 -> {
                System.out.print("Please select a title: ");
                String title = scanner.nextLine();

                Bson filter = Filters.eq("title", title);

                System.out.print("Please select the updated title: ");
                String newTitle = scanner.nextLine();

                System.out.print("Please select the updated year: ");
                int newYear = scanner.nextInt();
                scanner.nextLine();


                Bson update = Updates.combine(
                        Updates.set("year", newYear),
                        Updates.set("title", newTitle)
                );
                UpdateResult result = collection.updateOne(filter, update);

                if (result.wasAcknowledged()) {
                    System.out.println("Antal dokument uppdaterade: " + result.getModifiedCount());
                } else {
                    System.out.println("Uppdateringen bekräftades inte av servern.");
                }

            }
            case 4 -> {
                System.out.println("You choose to exit");
                Model model = new Model();
                model.run();
            }
            default -> System.out.println("Please put in a int between 1-4");
        }


    }

    @Override
    public void deleteMovie(String title) {
        Bson filter = Filters.eq("title", title);
        org.bson.Document document = collection.find(filter).first();

        FindIterable<org.bson.Document> dokument = collection.find();
        for (org.bson.Document doc : dokument) {
            if (doc.containsValue(title)) {
                System.out.println(filter);
            }
            System.out.println("""
                    Do you want to delete this?
                    1. Yes
                    2. No""");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {

                    Bson filter1 = Filters.eq("title", title);
                    DeleteResult result = collection.deleteOne(filter1);
                    if (result.wasAcknowledged()) {
                        System.out.println("Antal dokument raderade: " + result.getDeletedCount());
                        
                    } else {
                        System.out.println("Raderingen bekräftades inte av servern.");
                    }
                }
                case 2 -> {
                    System.out.println("You choose to exit");
                }
            }
        }

    }

    @Override
    public void insert(String title, int year) {

        org.bson.Document doc = new org.bson.Document();
        doc.append("title", title);
        doc.append("year", year);
//com.mongodb.client.result.InsertOneResult
        InsertOneResult result = collection.insertOne(doc);
// Kontrollera insättningen
        if (result.wasAcknowledged()) {
            BsonValue insertedId = result.getInsertedId();
            System.out.println("Insatt dokument med ID: " + insertedId);
        } else {
            System.out.println("Insättning misslyckades!");
        }
    }

    @Override
    public List<Document> findAll() {
        FindIterable<org.bson.Document> documents = collection.find();

        for (org.bson.Document doc : documents) {
            System.out.println(doc);
        }
        return List.of();
    }

    @Override
    public Document findByTitle(String title) {
        Bson filter = Filters.eq("title", title);
        org.bson.Document document = collection.find(filter).first();

        FindIterable<org.bson.Document> dokument = collection.find();
        for (org.bson.Document doc : dokument) {
            if (doc.containsValue(title)) {
                System.out.println(filter);

            }
        }


        return null;
    }


}
