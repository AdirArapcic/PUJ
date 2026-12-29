
package edu;

import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.codecs.configuration.CodecProvider;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;

public class MongoDBConnection {

    // adresa nase lokalne baze i naziv baze
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "CRMS_Database";

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    private MongoDBConnection() {}

    public static synchronized MongoDatabase getDatabase() {

        // ako veza ne postoji onda je pravimo
        if (database == null) {

            // ovo nam omogucava pretvaranje Java objekata u MongoDB dokumente
            CodecProvider pojoCodecProvider =
                    PojoCodecProvider.builder().automatic(true).build();

            CodecRegistry pojoCodecRegistry = fromRegistries(
                    MongoClientSettings.getDefaultCodecRegistry(),
                    fromProviders(pojoCodecProvider)
            );

            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new com.mongodb.ConnectionString(CONNECTION_STRING))
                    .codecRegistry(pojoCodecRegistry)
                    .build();

            mongoClient = MongoClients.create(settings);
            database = mongoClient.getDatabase(DATABASE_NAME);

            System.out.println("MongoDB connection established and database '" +
                    DATABASE_NAME + "' selected.");

            // kada ugasimo program zatvaramo i vezu sa bazom
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                closeConnection();
            }));
        }

        return database;
    }

    public static synchronized void closeConnection() {

        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
            database = null;

            System.out.println("MongoDB connection closed.");
        }
    }
}
