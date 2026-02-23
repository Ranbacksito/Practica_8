package org.example;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import java.time.LocalDate;
import java.util.Arrays;

public class PokedexRepository {
    private static final String FIELD_NAME = "name";
    private static final String FIELD_HEIGHT = "height";
    private static final String FIELD_TYPE = "type";
    private static final String FIELD_STATS_ATTACK = "stats.attack";
    private static final String FIELD_STATS_SPEED = "stats.speed";

    private final MongoCollection<Document> collection;

    public PokedexRepository(MongoCollection<Document> collection) {
        this.collection = collection;
    }


    public void getPokemonAltos() {
        System.out.println("\n1. Pokémon con altura >= 150cm:");
        collection.find(Filters.gte(FIELD_HEIGHT, 150))
                .sort(Sorts.descending(FIELD_HEIGHT))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME) + " (" + d.get(FIELD_HEIGHT) + "cm)"));
    }

    public void getPesadosDificiles() {
        System.out.println("\n2. Peso >= 80kg y capture_rate < 50:");
        collection.find(Filters.and(Filters.gte("weight", 80), Filters.lt("capture_rate", 50)))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getRojosMontaña() {
        System.out.println("\n3. Color rojo y de montaña:");
        collection.find(Filters.and(Filters.eq("color", "red"), Filters.eq("habitat", "mountain")))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getCrecimientoRapidoGen1() {
        System.out.println("\n4. Crecimiento rápido y Generación 1:");
        collection.find(Filters.and(Filters.eq("growth_rate", "fast"), Filters.eq("generation", "generation-i")))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getTextoCola() {
        System.out.println("\n5. Descripción en español contiene 'cola':");
        collection.find(Filters.regex("flavor_text_es", "cola", "i"))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getLegendariosOMiticos() {
        System.out.println("\n6. Legendarios o Míticos:");
        collection.find(Filters.or(Filters.eq("is_legendary", true), Filters.eq("is_mythical", true)))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getBichoYVolador() {
        System.out.println("\n7. Tipos Bicho Y Volador:");
        collection.find(Filters.all(FIELD_TYPE, Arrays.asList("bicho", "volador")))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getAmarilloDebilTierraRapido() {
        System.out.println("\n8. Amarillos, débiles a tierra y velocidad > 80:");
        collection.find(Filters.and(
                Filters.eq("color", "yellow"),
                Filters.eq("weaknesses", "tierra"),
                Filters.gt(FIELD_STATS_SPEED, 80)
        )).forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getBosqueNormalOVeneno() {
        System.out.println("\n9. Del bosque y tipo Normal O Veneno:");
        collection.find(Filters.and(
                Filters.eq("habitat", "forest"),
                Filters.in(FIELD_TYPE, "normal", "veneno")
        )).forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getFacilesSinEvolucion() {
        System.out.println("\n10. Capture rate >= 200 y sin next_evolution:");
        collection.find(Filters.and(
                Filters.gte("capture_rate", 200),
                Filters.exists("next_evolution", false)
        )).forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getHabilidadOculta() {
        System.out.println("\n11. Tienen habilidad oculta:");
        collection.find(Filters.eq("abilities.is_hidden", true))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void getHabilidadOcultaEmpiezaG() {
        System.out.println("\n12. Habilidad oculta que empieza por 'G':");
        collection.find(Filters.elemMatch("abilities",
                        Filters.and(Filters.regex("name", "^g", "i"), Filters.eq("is_hidden", true))))
                .forEach(d -> System.out.println(" - " + d.getString(FIELD_NAME)));
    }

    public void limitarAtaque100() {
        long modificados = collection.updateMany(
                Filters.gt(FIELD_STATS_ATTACK, 100),
                Updates.set(FIELD_STATS_ATTACK, 100)
        ).getModifiedCount();
        System.out.println("\n13. Ataque limitado a 100 en " + modificados + " Pokémon.");
    }

    public void incrementarVelocidadDragon() {
        long modificados = collection.updateMany(
                Filters.eq(FIELD_TYPE, "dragon"),
                Updates.inc(FIELD_STATS_SPEED, 5)
        ).getModifiedCount();
        System.out.println("\n14. Velocidad +5 a " + modificados + " Pokémon dragón.");
    }

    public void añadirFechaHabilidadOculta() {
        long modificados = collection.updateMany(
                Filters.eq("abilities.is_hidden", true),
                Updates.set("modificadoAFechaDe", LocalDate.now().toString())
        ).getModifiedCount();
        System.out.println("\n15. Fecha añadida a " + modificados + " Pokémon con hab. oculta.");
    }

    public void añadirHadaPikachu() {
        collection.updateOne(Filters.eq(FIELD_NAME, "Pikachu"), Updates.addToSet(FIELD_TYPE, "Fairy"));
        System.out.println("\n16. Añadido tipo Fairy a Pikachu.");
    }

    public void quitarUltimaDebilidadLucha() {
        long modificados = collection.updateMany(
                Filters.eq(FIELD_TYPE, "lucha"),
                Updates.popLast("weaknesses")
        ).getModifiedCount();
        System.out.println("\n17. Última debilidad eliminada en " + modificados + " Pokémon de tipo lucha.");
    }

    public void eliminarEvolucion003() {
        long modificados = collection.updateMany(
                Filters.exists("next_evolution"),
                Updates.pull("next_evolution", new Document("num", "003"))
        ).getModifiedCount();
        System.out.println("\n18. Evolución '003' eliminada en " + modificados + " Pokémon.");
    }

    public void añadirEntrenadorAshMostaza() {
        long modificados = collection.updateMany(
                Filters.in(FIELD_NAME, "Pikachu", "Charizard"),
                Updates.set("entrenador", "Ash Mostaza")
        ).getModifiedCount();
        System.out.println("\n19. Entrenador Ash Mostaza añadido a " + modificados + " Pokémon.");
    }

    public void eliminarEntrenador() {
        long eliminados = collection.updateMany(
                Filters.exists("entrenador"),
                Updates.unset("entrenador")
        ).getModifiedCount();
        System.out.println("\n20. Campo entrenador eliminado de " + eliminados + " Pokémon. (Perdón, Ash).");
    }

    public void eliminarGigantes() {
        long borrados = collection.deleteMany(Filters.gt(FIELD_HEIGHT, 200)).getDeletedCount();
        System.out.println("\n21. Eliminados " + borrados + " Pokémon que medían más de 200cm.");
    }

    public void eliminarPrimerLegendario() {
        Document borrado = collection.findOneAndDelete(Filters.eq("is_legendary", true));
        if (borrado != null) {
            System.out.println("\n22. Primer legendario eliminado: " + borrado.getString(FIELD_NAME));
        } else {
            System.out.println("\n22. No se encontraron legendarios para eliminar.");
        }
    }
}