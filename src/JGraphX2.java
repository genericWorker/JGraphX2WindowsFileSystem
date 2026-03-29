import com.mxgraph.layout.hierarchical.mxHierarchicalLayout;
import com.mxgraph.swing.mxGraphComponent;
import com.mxgraph.view.mxGraph;
import javax.swing.*;
import java.awt.*;
import java.io.Serial;
public class JGraphX2 extends JFrame {
    @Serial
    private static final long serialVersionUID = -2707712944901661771L;
    private static final int ROOT_HEIGHT = 70;   // Taller for the main title
    private static final int CHILD_HEIGHT = 70;  // Consistent for all children
    private static final int NODE_WIDTH = 115;   // Consistent width for all


    private static int count = 0;
    public JGraphX2(String title) {
        super(title);
        mxGraph graph = new mxGraph();
        fillGraphFromModel(graph);
        mxGraphComponent graphComponent = new mxGraphComponent(graph);
        // Translate the origin
        graphComponent.getGraphControl().setTranslate(new Point(20,20));
        getContentPane().add(graphComponent);
    }
    public static void main(String[] args) {
        JGraphX2 frame = new JGraphX2("Windows File System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     //   frame.setSize(2220 / 2 , 3200 / 2);
        frame.setBounds(15,50, 3830 / 2 , 1580 / 2);
        frame.setVisible(true);
    }
    public void fillGraphFromModel(mxGraph graph) {
        Object parent = graph.getDefaultParent();
        graph.getModel().beginUpdate();

        SimpleTreeNode<File> root = createSimpleTreeNode();
        try {
            Object vertex = graph.insertVertex(parent, null, root.getData(), 144,
                    0, NODE_WIDTH, CHILD_HEIGHT, getStyle(root.getData()));
            createGraphPoints(graph, parent, vertex, root);
            mxHierarchicalLayout layout = new mxHierarchicalLayout(graph);
            layout.setUseBoundingBox(false);
            layout.execute(parent);
        } finally {
            graph.getModel().endUpdate();
        }
    }
    public void createGraphPoints(mxGraph graph, Object parent, Object root,
                                  SimpleTreeNode<File> parentNode) {
        for (SimpleTreeNode<File> child : parentNode.getChildren()) {
            Object meRoot = graph.insertVertex(parent, null, child.getData(), 144,
                    0, NODE_WIDTH,CHILD_HEIGHT , getStyle(child.getData()));
            graph.insertEdge(parent, null, "", root , meRoot);
            if (child.childCount() > 0) {
// Recursively draw nodes
                createGraphPoints(graph, parent, meRoot, child);
            }
        }
    }
    // Helper function to create a node
    public SimpleTreeNode<File> Node(String name, String type) {
        count += 1;
        return new SimpleTreeNode<>(new File(name, type, count));
    }
    // Helper function to get the color data for a File
    public String getStyle(File file) {
        return switch (file.getType()) {
            case "File Folder" -> "rounded=1;fillColor=F8D775;fontColor=000000;fontSize=10;margin=2;";
            case "Executable File" ->
                    "rounded=1;fillColor=7289DA;fontColor=000000;fontSize=10;margin=2;";
            case "System File" -> "rounded=1;fillColor=FF7377;fontColor=000000;fontSize=10;margin=2;";
            case "Text Document" -> "rounded=1;fillColor=90EE90;fontColor=000000;fontSize=10;margin=2;";
            case "Local Disk" -> "rounded=1;fillColor=FF80FF;fontColor=000000;fontSize=10;margin=2;";
            default -> "rounded=1";
        };
    }
    public SimpleTreeNode<File> createSimpleTreeNode() {
        return Node("C:", "Local Disk").addChildren(
// Users
                Node("Users", "File Folder").addChildren(
                        Node("Professor", "File Folder").addChildren(
                                Node("Documents", "File Folder").addChildren(
                                        Node("Research Papers", "File Folder"),
                                        Node("Teaching Materials", "File Folder")
                                ),
                                Node("Downloads", "File Folder")
                        ),
                        Node("Student", "File Folder").addChildren(
                                Node("Homework", "File Folder").addChildren(
                                        Node("Final Essay", "Text Document")
                                ),
                                Node("Projects", "File Folder")
                        ),
                        Node("Maintenance", "File Folder").addChildren(
                                Node("Logs", "File Folder"),
                                Node("System Files", "File Folder"),
                                Node("Firewall", "File Folder"),
                                Node("Antivirus", "File Folder")
                        )
                ),
// Program Files
                Node("Program Files", "File Folder").addChildren(
                        Node("Java", "File Folder").addChildren(
                                Node("openjdk-21.0.1", "File Folder").addChildren(
                                        Node("bin", "File Folder").addChildren(
                                                Node("java.exe", "Executable File"),
                                                        Node("javac.exe", "Executable File")
                                                        ),
                                                        Node("lib", "File Folder")
                                                )
                                        ),
                                        Node("Microsoft Office", "File Folder").addChildren(
                                                Node("Word", "Executable File"),
                                                Node("Excel", "Executable File"),
                                                Node("PowerPoint", "Executable File")
                                        )
                                ),
// Windows
                                Node("Windows", "File Folder").addChildren(
                                        Node("System32", "File Folder").addChildren(
                                                Node("drivers", "File Folder").addChildren(
                                                        Node("etc", "File Folder").addChildren(
                                                                Node("hosts", "System File")
                                                        )
                                                )
                                        ),
                                        Node("Program Files", "File Folder")
                                ),
                                Node("pagefile.sys", "System File"),
                                Node("hiberfil.sys", "System File")
                        );
    }
    // Backup not used
    public void graphUpdate() {
        mxGraph graph = new mxGraph();
        Object parent = graph.getDefaultParent();
        graph.getModel().beginUpdate();
        try {
//Notice that the parent is the default parent...
//The hierarchical structure looks great, but I cannot collapse/expand the tree.
            Object vDogsRoot = graph.insertVertex(parent, null, "Whale", 80, 0, 80,
                    30);
            Object v2 = graph.insertVertex(parent, null, "Shar Pei", 0, 0, 80, 30);
            Object v3 = graph.insertVertex(parent, null, "Pug", 0, 0, 80, 30);
            Object v4 = graph.insertVertex(parent, null, "Cocker Spaniel", 0, 0,
                    80, 30);
            Object v5 = graph.insertVertex(parent, null, "Pit Bull", 0, 0, 80, 30);
            Object v6 = graph.insertVertex(parent, null, "Chihuahua", 0, 0, 80,
                    30);
            Object v7 = graph.insertVertex(null, null, "GrandPuppy", 0, 0, 90, 30);
            Object v8 = graph.insertVertex(null, null, "GrandPuppy2", 0, 0, 90,
                    30);
            Object v9 = graph.insertVertex(null, null, "GrandPuppy3", 0, 0, 90,
                    30);
            graph.insertEdge(parent, null, "", vDogsRoot, v2);
            graph.insertEdge(parent, null, "", vDogsRoot, v3);
            graph.insertEdge(parent, null, "", vDogsRoot, v4);
            graph.insertEdge(parent, null, "", vDogsRoot, v5);
            graph.insertEdge(parent, null, "", vDogsRoot, v6);
            graph.insertEdge(v6, null, "", v6, v7);
            graph.insertEdge(v6, null, "", v6, v8);
            graph.insertEdge(v6, null, "", v6, v9);
            mxHierarchicalLayout layout = new mxHierarchicalLayout(graph);
            layout.setUseBoundingBox(false);
            layout.execute(parent);
        } finally {
            graph.getModel().endUpdate();
        }
        mxGraphComponent graphComponent = new mxGraphComponent(graph);
        getContentPane().add(graphComponent);
    }
}
