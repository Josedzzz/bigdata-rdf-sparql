package org.example;

import org.apache.jena.rdf.model.*;
import org.apache.jena.vocabulary.RDF;
import java.io.FileOutputStream;

public class CreateRDFModel {

    public static final String MOVIE_NS = "http://example.org/movie/";

    public static void main(String[] args) {
        System.out.println("Creating RDF model with real Cinema Colombia movies...");

        Model model = ModelFactory.createDefaultModel();

        // Define namespaces
        model.setNsPrefix("movie", MOVIE_NS);
        model.setNsPrefix("rdf", "http://www.w3.org/1999/02/22-rdf-syntax-ns#");

        // Create classes
        Resource movieClass = model.createResource(MOVIE_NS + "Movie");
        Resource directorClass = model.createResource(MOVIE_NS + "Director");
        Resource genreClass = model.createResource(MOVIE_NS + "Genre");
        Resource actorClass = model.createResource(MOVIE_NS + "Actor");

        // Create properties
        Property title = model.createProperty(MOVIE_NS, "title");
        Property duration = model.createProperty(MOVIE_NS, "duration");
        Property rating = model.createProperty(MOVIE_NS, "rating");
        Property director = model.createProperty(MOVIE_NS, "director");
        Property genre = model.createProperty(MOVIE_NS, "genre");
        Property synopsis = model.createProperty(MOVIE_NS, "synopsis");
        Property format = model.createProperty(MOVIE_NS, "format");
        Property nowShowing = model.createProperty(MOVIE_NS, "nowShowing");
        Property name = model.createProperty(MOVIE_NS, "name");
        Property genreName = model.createProperty(MOVIE_NS, "genreName");
        Property nationality = model.createProperty(MOVIE_NS, "nationality");
        Property country = model.createProperty(MOVIE_NS, "country");
        Property language = model.createProperty(MOVIE_NS, "language");
        Property actor = model.createProperty(MOVIE_NS, "actor");
        Property actorName = model.createProperty(MOVIE_NS, "actorName");

        // Create genres based on real movie classifications
        Resource actionGenre = model.createResource(MOVIE_NS + "genre/Action")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Action");

        Resource scifiGenre = model.createResource(MOVIE_NS + "genre/ScienceFiction")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Science Fiction");

        Resource documentaryGenre = model.createResource(MOVIE_NS + "genre/Documentary")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Documentary");

        Resource horrorGenre = model.createResource(MOVIE_NS + "genre/Horror")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Horror");

        Resource dramaGenre = model.createResource(MOVIE_NS + "genre/Drama")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Drama");

        Resource animationGenre = model.createResource(MOVIE_NS + "genre/Animation")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Animation");

        Resource musicGenre = model.createResource(MOVIE_NS + "genre/Music")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Music");

        Resource fantasyGenre = model.createResource(MOVIE_NS + "genre/Fantasy")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Fantasy");

        Resource thrillerGenre = model.createResource(MOVIE_NS + "genre/Thriller")
                .addProperty(RDF.type, genreClass)
                .addProperty(genreName, "Thriller");

        // Create directors
        Resource joachim = model.createResource(MOVIE_NS + "director/JoachimRonning")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Joachim Rønning")
                .addProperty(nationality, "Norwegian");

        Resource gabriela = model.createResource(MOVIE_NS + "director/GabrielaCavanagh")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Gabriela Cavanagh")
                .addProperty(nationality, "American");

        Resource jennifer = model.createResource(MOVIE_NS + "director/JenniferTiexiera")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Jennifer Tiexiera")
                .addProperty(nationality, "American");

        Resource shinobu = model.createResource(MOVIE_NS + "director/ShinobuYaguchi")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Shinobu Yaguchi")
                .addProperty(nationality, "Japanese");

        Resource derek = model.createResource(MOVIE_NS + "director/DerekCianfrance")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Derek Cianfrance")
                .addProperty(nationality, "American");

        Resource waldemar = model.createResource(MOVIE_NS + "director/WaldemarFast")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Waldemar Fast")
                .addProperty(nationality, "German");

        Resource wasabimayo = model.createResource(MOVIE_NS + "director/Wasabimayo")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Wasabimayo")
                .addProperty(nationality, "Korean");

        Resource dan = model.createResource(MOVIE_NS + "director/DanTrachtenberg")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Dan Trachtenberg")
                .addProperty(nationality, "American");

        Resource hybe = model.createResource(MOVIE_NS + "director/Hybe")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Hybe")
                .addProperty(nationality, "Korean");

        Resource jon = model.createResource(MOVIE_NS + "director/JonChu")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Jon M. Chu")
                .addProperty(nationality, "American");

        Resource ruben = model.createResource(MOVIE_NS + "director/RubenFleischer")
                .addProperty(RDF.type, directorClass)
                .addProperty(name, "Ruben Fleischer")
                .addProperty(nationality, "American");

        // Create movies with real data from Cine Colombia
        Resource tron = model.createResource(MOVIE_NS + "movie/1")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Tron: Ares")
                .addProperty(duration, model.createTypedLiteral(125))
                .addProperty(rating, "PG-13")
                .addProperty(director, joachim)
                .addProperty(genre, scifiGenre)
                .addProperty(country, "United States of America")
                .addProperty(language, "English")
                .addProperty(synopsis, "New installment in the Tron franchise featuring advanced digital world and human-AI interactions")
                .addProperty(format, "3D")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource rebbeca = model.createResource(MOVIE_NS + "movie/2")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Rebbeca: Becky G")
                .addProperty(duration, model.createTypedLiteral(95))
                .addProperty(rating, "PG")
                .addProperty(director, gabriela)
                .addProperty(director, jennifer)
                .addProperty(genre, documentaryGenre)
                .addProperty(country, "United States of America")
                .addProperty(language, "English, Spanish")
                .addProperty(synopsis, "REBBECA nos invita al mundo de Becky G. Mientras su carrera alcanza nuevas alturas, Becky explora sus raíces y comparte una historia íntima de pérdida, amor, dolor y sanación.")
                .addProperty(format, "2D")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource dollhouse = model.createResource(MOVIE_NS + "movie/3")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Dollhouse")
                .addProperty(duration, model.createTypedLiteral(108))
                .addProperty(rating, "R")
                .addProperty(director, shinobu)
                .addProperty(genre, horrorGenre)
                .addProperty(country, "Japan")
                .addProperty(language, "Japanese")
                .addProperty(synopsis, "Tras la pérdida de su pequeña hija, una mujer encuentra en un mercado de antigüedades una muñeca idéntica a la niña. Al principio la muñeca servirá de consuelo para sobrellevar el duelo, pero pronto su presencia se vuelve aterradora y hostil.")
                .addProperty(format, "2D")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource roofman = model.createResource(MOVIE_NS + "movie/4")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Roofman")
                .addProperty(duration, model.createTypedLiteral(132))
                .addProperty(rating, "R")
                .addProperty(director, derek)
                .addProperty(genre, dramaGenre)
                .addProperty(country, "United States of America")
                .addProperty(language, "English")
                .addProperty(synopsis, "La historia del ladrón de tejados, Jeffrey Manchester, y su tiempo como fugitivo eludiendo la captura.")
                .addProperty(format, "2D")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource grandPrix = model.createResource(MOVIE_NS + "movie/5")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Grand Prix of Europe")
                .addProperty(duration, model.createTypedLiteral(98))
                .addProperty(rating, "PG")
                .addProperty(director, waldemar)
                .addProperty(genre, animationGenre)
                .addProperty(country, "Germany, United Kingdom")
                .addProperty(language, "English, German")
                .addProperty(synopsis, "Edda, una joven ratoncita con grandes sueños de convertirse en piloto de carreras, vive en el vibrante mundo de una feria dirigida por su padre, Erwin.")
                .addProperty(format, "2D")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource twice = model.createResource(MOVIE_NS + "movie/6")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Twice One in a Million")
                .addProperty(duration, model.createTypedLiteral(120))
                .addProperty(rating, "PG")
                .addProperty(director, wasabimayo)
                .addProperty(genre, documentaryGenre)
                .addProperty(genre, musicGenre)
                .addProperty(country, "Korea, Republic of")
                .addProperty(language, "Korean")
                .addProperty(synopsis, "Este documental recorre la primera década de TWICE: años de esfuerzo, giras internacionales y reflexiones sobre su crecimiento, amistad y sueños.")
                .addProperty(format, "2D")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource predator = model.createResource(MOVIE_NS + "movie/7")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Predator: Badlands")
                .addProperty(duration, model.createTypedLiteral(118))
                .addProperty(rating, "R")
                .addProperty(director, dan)
                .addProperty(genre, scifiGenre)
                .addProperty(genre, actionGenre)
                .addProperty(country, "United States of America")
                .addProperty(language, "English")
                .addProperty(synopsis, "La nueva entrega de la franquicia DEPREDADOR está ambientada en un futuro distante, en un planeta remoto, donde un joven depredador desterrado por su clan encuentra una aliada inesperada.")
                .addProperty(format, "IMAX")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource seventeen = model.createResource(MOVIE_NS + "movie/8")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Seventeen World Tour [NEW_] In Japan: Live Viewing")
                .addProperty(duration, model.createTypedLiteral(150))
                .addProperty(rating, "PG")
                .addProperty(director, hybe)
                .addProperty(genre, musicGenre)
                .addProperty(genre, documentaryGenre)
                .addProperty(country, "Korea, Republic of")
                .addProperty(language, "Korean")
                .addProperty(synopsis, "Para celebrar su décimo aniversario, SEVENTEEN emprende una nueva y monumental aventura con su gira mundial [NEW_], que simboliza un nuevo comienzo y un universo infinito de posibilidades.")
                .addProperty(format, "2D")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource wicked = model.createResource(MOVIE_NS + "movie/9")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Wicked: for Good")
                .addProperty(duration, model.createTypedLiteral(142))
                .addProperty(rating, "PG-13")
                .addProperty(director, jon)
                .addProperty(genre, fantasyGenre)
                .addProperty(country, "United Kingdom, United States of America")
                .addProperty(language, "English")
                .addProperty(synopsis, "Tras desafiar al régimen totalitario del Mago en Oz, Elphaba debe enfrentarse a su identidad como Bruja Mala del Oeste.")
                .addProperty(format, "IMAX")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        Resource nowYouSeeMe = model.createResource(MOVIE_NS + "movie/10")
                .addProperty(RDF.type, movieClass)
                .addProperty(title, "Now You See Me: Now You Don't")
                .addProperty(duration, model.createTypedLiteral(128))
                .addProperty(rating, "PG-13")
                .addProperty(director, ruben)
                .addProperty(genre, thrillerGenre)
                .addProperty(genre, actionGenre)
                .addProperty(country, "United States of America")
                .addProperty(language, "English")
                .addProperty(synopsis, "Los Cuatro Jinetes están de regreso… y no vienen solos. Una nueva generación de ilusionistas se une al equipo para llevar la magia al siguiente nivel.")
                .addProperty(format, "2D")
                .addProperty(nowShowing, model.createTypedLiteral(true));

        // Save to file
        try (FileOutputStream out = new FileOutputStream("movies.rdf")) {
            model.write(out, "RDF/XML-ABBREV");
            System.out.println("RDF model saved successfully as 'movies.rdf'");
            System.out.println("Total movies added: 10");
            System.out.println("Total triples created: " + model.size());
        } catch (Exception e) {
            System.err.println("Error saving RDF file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}