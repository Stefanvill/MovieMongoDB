import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.InsertOneResult;
import org.bson.BsonValue;
import org.bson.Document;
import org.bson.conversions.Bson;

public class Main {
    public static void main(String[] args) {

        String connectionString = "mongodb+srv://steffeandres:steffe05@movie.c3ilfhv.mongodb.net/?appName=Movie";
        try (MongoClient mongoClient = MongoClients.create(connectionString)) {

            MongoDatabase database = mongoClient.getDatabase("Movie");
            MongoCollection<Document> collection = database.getCollection("movies");


//            Document doc = new Document();
//            doc.append("title", "Shutter islan");
//            doc.append("year", 1992);
////com.mongodb.client.result.InsertOneResult
//            InsertOneResult result = collection.insertOne(doc);
//// Kontrollera insättningen
//            if (result.wasAcknowledged()) {
//                BsonValue insertedId = result.getInsertedId();
//                System.out.println("Insatt dokument med ID: " + insertedId);
//            } else {
//                System.out.println("Insättning misslyckades!");
//            }
//            System.out.println("Connected to MongoDB!");

//            FindIterable<Document> documents = collection.find();
//            for (Document doc : documents) {
//
//                System.out.println(doc.toJson());
//            }

            Bson filter = Filters.eq("title", "Pulp fiction");
            Document document = collection.find(filter).first();

            FindIterable<Document> dokument = collection.find();
            for (Document doc : dokument) {
                if (doc.containsValue("Pulp fiction")) {
                    System.out.println(filter);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
