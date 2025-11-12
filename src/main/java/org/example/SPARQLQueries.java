package org.example;

import org.apache.jena.query.*;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import java.io.FileInputStream;

public class SPARQLQueries {

    public static void main(String[] args) {
        System.out.println("Executing SPARQL queries on real Cinema Colombia data...");

        // Load the RDF model
        Model model = ModelFactory.createDefaultModel();
        try {
            model.read(new FileInputStream("movies.rdf"), null);
            System.out.println("RDF model loaded successfully");
        } catch (Exception e) {
            System.err.println("Error loading RDF file: " + e.getMessage());
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("CINEMA COLOMBIA - SPARQL QUERY RESULTS");
        System.out.println("=".repeat(60) + "\n");

        // Query 1: All movies currently showing
        executeQuery(model, "1. All movies currently showing in Cinema Colombia",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?duration ?rating ?country ?language\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:duration ?duration ;\n" +
                        "         movie:rating ?rating ;\n" +
                        "         movie:country ?country ;\n" +
                        "         movie:language ?language ;\n" +
                        "         movie:nowShowing true .\n" +
                        "}\n" +
                        "ORDER BY ?title");

        // Query 2: Movies in English
        executeQuery(model, "2. Movies available in English",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?language\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:language ?language ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  FILTER (contains(?language, 'English'))\n" +
                        "}");

        // Query 3: Movies by country
        executeQuery(model, "3. Movies from United States",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?country\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:country ?country ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  FILTER (contains(?country, 'United States'))\n" +
                        "}");

        // Query 4: Movies longer than 2 hours
        executeQuery(model, "4. Movies longer than 120 minutes",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?duration\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:duration ?duration ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  FILTER (?duration > 120)\n" +
                        "}\n" +
                        "ORDER BY DESC(?duration)");

        // Query 5: Movies by genre
        executeQuery(model, "5. Science Fiction movies",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?genre\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:genre ?genreUri ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  ?genreUri movie:genreName ?genre .\n" +
                        "  FILTER (contains(?genre, 'Science Fiction'))\n" +
                        "}");

        // Query 6: Documentary movies
        executeQuery(model, "6. Documentary movies",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?genre\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:genre ?genreUri ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  ?genreUri movie:genreName ?genre .\n" +
                        "  FILTER (contains(?genre, 'Documentary'))\n" +
                        "}");

        // Query 7: Movies in IMAX format
        executeQuery(model, "7. Movies available in IMAX",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?format\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:format ?format ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  FILTER (contains(?format, 'IMAX'))\n" +
                        "}");

        // Query 8: Movies by rating
        executeQuery(model, "8. PG-13 rated movies",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?rating\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:rating ?rating ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  FILTER (?rating = 'PG-13')\n" +
                        "}");

        // Query 9: International movies (non-English)
        executeQuery(model, "9. Non-English language movies",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?language ?country\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:language ?language ;\n" +
                        "         movie:country ?country ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  FILTER (!contains(?language, 'English'))\n" +
                        "}");

        // Query 10: Movie count by country
        executeQuery(model, "10. Movie count by country",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?country (COUNT(?movie) as ?total)\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:country ?country ;\n" +
                        "         movie:nowShowing true .\n" +
                        "}\n" +
                        "GROUP BY ?country\n" +
                        "ORDER BY DESC(?total)");

        // Query 11: Short movies (less than 100 minutes)
        executeQuery(model, "11. Movies shorter than 100 minutes",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?duration\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:duration ?duration ;\n" +
                        "         movie:nowShowing true .\n" +
                        "  FILTER (?duration < 100)\n" +
                        "}");

        // Query 12: Complete movie information
        executeQuery(model, "12. Complete movie information",
                "PREFIX movie: <http://example.org/movie/>\n" +
                        "SELECT ?title ?duration ?rating ?country ?language ?format\n" +
                        "WHERE {\n" +
                        "  ?movie a movie:Movie ;\n" +
                        "         movie:title ?title ;\n" +
                        "         movie:duration ?duration ;\n" +
                        "         movie:rating ?rating ;\n" +
                        "         movie:country ?country ;\n" +
                        "         movie:language ?language ;\n" +
                        "         movie:format ?format ;\n" +
                        "         movie:nowShowing true .\n" +
                        "}\n" +
                        "ORDER BY ?title");
    }

    private static void executeQuery(Model model, String title, String queryString) {
        System.out.println(title);
        System.out.println("-".repeat(50));

        try {
            Query query = QueryFactory.create(queryString);
            try (QueryExecution qexec = QueryExecutionFactory.create(query, model)) {
                ResultSet results = qexec.execSelect();

                if (!results.hasNext()) {
                    System.out.println("No results found.");
                } else {
                    ResultSetFormatter.out(System.out, results, query);
                }
            }
        } catch (Exception e) {
            System.err.println("Query error: " + e.getMessage());
        }

        System.out.println("\n");
    }
}