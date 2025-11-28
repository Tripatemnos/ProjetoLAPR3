package ESINF.Graph;

import ESINF.Tree2.TreeNode2;
import guru.nidi.graphviz.attribute.Label;
import guru.nidi.graphviz.attribute.Shape;
import guru.nidi.graphviz.engine.Format;
import guru.nidi.graphviz.engine.Graphviz;
import guru.nidi.graphviz.model.Graph;
import guru.nidi.graphviz.model.Node;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import static guru.nidi.graphviz.model.Factory.graph;
import static guru.nidi.graphviz.model.Factory.node;
import static guru.nidi.graphviz.model.Link.to;

public class GraphBuilder2 {

    private static Map<Integer, String> operationNames;

    public static void generateBOMSVGFromTree(TreeNode2<String> root, String outputPath, Map<Integer, String> operationNames) throws IOException {
        GraphBuilder2.operationNames = operationNames;
        Graph g = graph("BOM").directed();
        g = addNodesBOM(g, root);
        Graphviz.fromGraph(g).width(700).render(Format.SVG).toFile(new File(outputPath));
    }

    public static void generateBOOSVGFromTree(TreeNode2<String> root, String outputPath, Map<Integer, String> operationNames) throws IOException {
        GraphBuilder2.operationNames = operationNames;
        Graph g = graph("BOO").directed();
        g = addNodesBOO(g, root);
        Graphviz.fromGraph(g).width(700).render(Format.SVG).toFile(new File(outputPath));
    }

    private static Graph addNodesBOM(Graph g, TreeNode2<String> node) {
        if (!node.data.equals("Root")) {
            String nodeName = node.data;
            Node n;
            if (nodeName.contains("---")) {
                n = node(nodeName).with(Label.of(nodeName), Shape.ELLIPSE); // Material node
            } else {
                n = node(nodeName).with(Label.of(nodeName), Shape.HEXAGON); // Process node
            }
            for (TreeNode2<String> child : node.children) {
                String childName = child.data;
                Node childNode;
                if (childName.contains("---")) {
                    childNode = node(childName).with(Label.of(childName), Shape.ELLIPSE);
                } else {
                    childNode = node(childName).with(Label.of(childName), Shape.HEXAGON);
                }
                g = g.with(n.link(to(childNode)));
                g = addNodesBOM(g, child);
            }
        } else {
            for (TreeNode2<String> child : node.children) {
                g = addNodesBOM(g, child);
            }
        }
        return g;
    }

    private static Graph addNodesBOO(Graph g, TreeNode2<String> node) {
        if (!node.data.equals("Root")) {
            String nodeName = node.data;
            String[] parts = nodeName.split(" --- ");
            Node rectangleNode = node(parts[0]).with(Label.of(parts[0]), Shape.RECTANGLE); // Initial part

            g = g.with(rectangleNode);

            if (parts.length > 1) {
                Node ellipseNode = node(parts[1]).with(Label.of(parts[1]), Shape.ELLIPSE); // Information after ---
                g = g.with(rectangleNode.link(to(ellipseNode).with(Label.of(""))));
            }

            for (TreeNode2<String> child : node.children) {
                g = addNodesBOO(g, child);
                String childName = child.data;
                String[] childParts = childName.split(" --- ");
                Node childRectangleNode = node(childParts[0]).with(Label.of(childParts[0]), Shape.RECTANGLE);

                g = g.with(rectangleNode.link(to(childRectangleNode).with(Label.of(""))));

                if (childParts.length > 1) {
                    Node childEllipseNode = node(childParts[1]).with(Label.of(childParts[1]), Shape.ELLIPSE);
                    g = g.with(childRectangleNode.link(to(childEllipseNode).with(Label.of(""))));
                }
            }
        } else {
            for (TreeNode2<String> child : node.children) {
                g = addNodesBOO(g, child);
            }
        }
        return g;
    }
}
