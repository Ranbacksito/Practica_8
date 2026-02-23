package org.example;

import com.mongodb.client.MongoCollection;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import org.bson.Document;
import java.io.File;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class DataLoader {
    public static void loadJsonToMongo(MongoCollection<Document> collection) {
        if (collection.countDocuments() > 0) return; // No duplicar datos

        try {
            ObjectMapper mapper = new ObjectMapper();
            List<Map<String, Object>> data = mapper.readValue(
                    new File("C:\\Users\\email\\IdeaProjects\\Practica_VIII\\src\\main\\resources\\pokedex_poke_api.json"),
                    new TypeReference<List<Map<String, Object>>>() {}
            );

            List<Document> documents = new ArrayList<>();
            for (Map<String, Object> item : data) {
                documents.add(new Document(item));
            }
            collection.insertMany(documents);
            System.out.println("--- Datos cargados correctamente ---");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
