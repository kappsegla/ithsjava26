package database.mongodb;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.model.Filters;

import java.util.stream.StreamSupport;

//Run in docker with
//docker run -p 27017:27017 --name atlas-local -d mongodb/mongodb-atlas-local

public class Main {
    static void main() {

        String uri = "mongodb://localhost:27017";

        try (MongoClient client = MongoClients.create(uri)) {
            var database = client.getDatabase("test");
            var collection = database.getCollection("users");

            //Read one document
            var document = collection.find().first();
            if (document == null)
                IO.println("No users found");
            else {
                IO.println(document.toJson());
                document.append("country", "Sweden");
                var filter = Filters.eq("_id", document.getObjectId("_id"));
                collection.replaceOne(filter, document);
            }

            var result = collection.find();
            //Iteratable
            for( var doc : result){
                System.out.println(doc.toJson());
            }
            //Stream
            StreamSupport.stream(result.spliterator(), false)
                    .map(d-> d.get("name"))
                    .forEach(System.out::println);
        }
    }
}
