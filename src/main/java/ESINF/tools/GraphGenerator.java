package ESINF.tools;

import ESINF.domain.Article;
import ESINF.domain.BOO;
import guru.nidi.graphviz.attribute.Color;
import guru.nidi.graphviz.attribute.Label;
import guru.nidi.graphviz.attribute.Shape;
import guru.nidi.graphviz.engine.Format;
import guru.nidi.graphviz.engine.Graphviz;
import guru.nidi.graphviz.model.MutableGraph;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static guru.nidi.graphviz.model.Factory.*;

public class GraphGenerator {

    private List<Article> articles;
    private List<BOO> boos;

    public GraphGenerator(String pathItems, String pathBOOs) throws FileNotFoundException {
        this.articles = Import.importArticle(pathItems);
        this.boos = Import.importBOO(pathBOOs);
    }

    public void getItemsGraphs() {
        File outputDirectory = new File("src/main/java/ESINF/output");
        clearOutputDirectory(outputDirectory);

        if (articles == null || articles.isEmpty()) {
            System.err.println("No articles found to generate graphs.");
            return;
        }

        articles.forEach(item -> {
            if (item != null) {
                generateGraphForArticle(item);
            } else {
                System.err.println("Encountered null article.");
            }
        });
    }

    public void getOperationsGraphs() {
        File outputDirectory = new File("src/main/java/ESINF/output");
        clearOutputDirectory(outputDirectory);

        if (boos == null || boos.isEmpty()) {
            System.err.println("No BOOs found to generate graphs.");
            return;
        }

        boos.forEach(boo -> {
            if (boo != null) {
                generateGraphForBOO(boo);
            } else {
                System.err.println("Encountered null BOO.");
            }
        });
    }

    private void clearOutputDirectory(File outputDirectory) {
        if (!outputDirectory.exists()) {
            if (!outputDirectory.mkdirs()) {
                System.err.println("Failed to create output directory.");
                return;
            }
        }

        if (outputDirectory.isDirectory()) {
            List<File> listOfFiles = Arrays.stream(Objects.requireNonNull(outputDirectory.listFiles())).toList();
            listOfFiles.forEach(File::delete);
        } else {
            System.err.println("Output directory is not a directory.");
        }
    }

    private void generateGraphForArticle(Article item) {
        if (item == null) {
            System.err.println("Article is null.");
            return;
        }

        File outputFile = new File(String.format("src/main/java/ESINF/output/%sProductStructure.svg", item.getId()));

        if (outputFile.exists()) {
            return;
        }

        try {
            MutableGraph graph = mutGraph("graph")
                    .setDirected(false)
                    .add(node(String.valueOf(item.getId())).with(Label.of(String.valueOf(item.getId())), Shape.BOX, Color.LIGHTGRAY.fill()));

            item.getOperations().forEach(operation ->
                    graph.add(node(String.valueOf(operation)).link(node(String.valueOf(item.getId())))));

            Graphviz.fromGraph(graph)
                    .width(800)
                    .render(Format.SVG)
                    .toFile(outputFile);

        } catch (IOException e) {
            System.err.println("Error generating graph for Article: " + e.getMessage());
        }
    }

    private void generateGraphForBOO(BOO boo) {
        if (boo == null) {
            System.err.println("BOO is null.");
            return;
        }

        File outputFile = new File(String.format("src/main/java/ESINF/output/%sOperationalStructure.svg", boo.getOperationId()));

        if (outputFile.exists()) {
            return;
        }

        try {
            MutableGraph graph = mutGraph("graph")
                    .setDirected(false)
                    .add(node(String.valueOf(boo.getOperationId())).with(Label.of(String.valueOf(boo.getOperationId())), Shape.BOX, Color.LIGHTGRAY.fill()));

            boo.getOperation().forEach(operation ->
                    graph.add(node(String.valueOf(operation)).link(node(String.valueOf(boo.getOperationId())))));

            Graphviz.fromGraph(graph)
                    .width(800)
                    .render(Format.SVG)
                    .toFile(outputFile);

        } catch (IOException e) {
            System.err.println("Error generating graph for BOO: " + e.getMessage());
        }
    }
}