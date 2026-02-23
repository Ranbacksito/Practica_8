package org.example;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class Main {
    public static void main(String[] args) {

        MongoDatabase db = MongoConnection.getDatabase();
        MongoCollection<Document> collection = db.getCollection("pokemon");

        PokedexRepository pokedex = new PokedexRepository(collection);

        System.out.println("=========================================");
        System.out.println("  INICIANDO CONSULTAS PROFESOR ABEDUL ");
        System.out.println("=========================================");

        pokedex.getPokemonAltos();
        pokedex.getPesadosDificiles();
        pokedex.getRojosMontaña();
        pokedex.getCrecimientoRapidoGen1();
        pokedex.getTextoCola();
        pokedex.getLegendariosOMiticos();
        pokedex.getBichoYVolador();
        pokedex.getAmarilloDebilTierraRapido();
        pokedex.getBosqueNormalOVeneno();
        pokedex.getFacilesSinEvolucion();
        pokedex.getHabilidadOculta();
        pokedex.getHabilidadOcultaEmpiezaG();

        pokedex.limitarAtaque100();
        pokedex.incrementarVelocidadDragon();
        pokedex.añadirFechaHabilidadOculta();
        pokedex.añadirHadaPikachu();
        pokedex.quitarUltimaDebilidadLucha();
        pokedex.eliminarEvolucion003();
        pokedex.añadirEntrenadorAshMostaza();
        pokedex.eliminarEntrenador();

        pokedex.eliminarGigantes();
        pokedex.eliminarPrimerLegendario();

        System.out.println("\n=========================================");
        System.out.println("       FIN DE LAS OPERACIONES          ");
        System.out.println("=========================================");

        MongoConnection.close();
    }
}