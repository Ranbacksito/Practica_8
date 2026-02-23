package org.example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;


public class MongoConnection {
    private static final String URI = "mongodb+srv://emailpersonal12345_db_user:micontraseña@cluster0.nmfbini.mongodb.net/?appName=Cluster0";
    private static final String DATABASE_NAME = "pokedex_db";

    private static MongoClient mongoClient = null;

    public static MongoDatabase getDatabase() {
        if (mongoClient == null) {
            try {
                mongoClient = MongoClients.create(URI);
                System.out.println("✅ Conexión a MongoDB establecida.");
            } catch (Exception e) {
                System.err.println("❌ Error al conectar a MongoDB: " + e.getMessage());
            }
        }
        return mongoClient.getDatabase(DATABASE_NAME);
    }

    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("🔌 Conexión cerrada.");
        }
    }
}