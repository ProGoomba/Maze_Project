import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

// JS: The code to open and read the files is fine, but I would have put it in a separate
// "reader" class, maybe called MazeReader.  This would build a Maze object.  An engine to read
// a maze in some file format is not the Maze itself.  Think of it like the set of plans for a
// house, and the people who construct the house; they are not the same as the house.  

public class Maze {

    private Node[] nodes;
    private Arc[] arcs;

    private Node startNode;
    private Node endNode;

    public Maze(String nodeFile, String arcFile)
            throws IOException {

        readNodes(nodeFile);
        readArcs(arcFile);

    }


    private int countLines(String fileName)
            throws IOException {

        int count = 0;

        try (Scanner sc = new Scanner(Paths.get(fileName))) {

            while (sc.hasNextLine()) {
                if (!sc.nextLine().trim().isEmpty()) {
                    count++;
                }
            }
        }

        return count;


    }

    private void readNodes(String fileName)
            throws IOException {

        nodes = new Node[countLines(fileName)];

        int index = 0;

        try (Scanner sc = new Scanner(Paths.get(fileName))) {

            while (sc.hasNextLine()) {

                String line = sc.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0].trim());
                int x = Integer.parseInt(data[1].trim());
                int y = Integer.parseInt(data[2].trim());

                String status = "";

                if (data.length > 3) {
                    status = data[3].trim();
                }

                Node node = new Node(id, x, y);

                nodes[index] = node;

                if (status.equalsIgnoreCase("Start")) {
                    startNode = node;
                }

                if (status.equalsIgnoreCase("End")) {
                    endNode = node;
                }

                index++;
            }
        }
    }

    public Node findNodeById(int id) {
        for (int i = 0; i < nodes.length; i++) {
            if (nodes[i].Id == id) {
                return nodes[i];
            }

        }
        return null;
    }

    private void readArcs(String fileName)
            throws IOException {
        arcs = new Arc[countLines(fileName)];

        int index = 0;

        try (Scanner sc = new Scanner(Paths.get(fileName))) {
            while (sc.hasNextLine()) {

                String line = sc.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }
                String[] data = line.split(",");
                int id1 = Integer.parseInt(data[0].trim());
                int id2 = Integer.parseInt(data[1].trim());

                double value = Double.parseDouble(
                        data[2].trim());

                arcs[index] = new Arc(id1, id2, value);
                index++;
            }


        }
    }

    // JS: Good idea to hvae these capabilities, but I would have instead made these functions
    // form String objects with all the data.  That way the main program could print them to System.out
    // or do whatever it wanted. it is not generally a good idea to put I/O directly into objects. 
    // Imagine a real estate listing describing a house: that is not the same as the actual house.  

    public void printNodes() {
        for (Node node : nodes) {
            System.out.println(node.Id + ", " + node.xCoordinate + ", " + node.yCoordinate + ", " + node.status);
        }

    }

    public void printArcs() {
        for (Arc arc : arcs) {
            System.out.println(arc.node_id1 + ", " + arc.node_id2 + ", " + arc.arc_Value);
        }
    }

    public Node[] getNodes() {
        return nodes;
    }

    public Arc[] getArcs() {
        return arcs;
    }

    public Node getStartNode() {
        return startNode;
    }

    public Node getEndNode() {
        return endNode;
    }

}
