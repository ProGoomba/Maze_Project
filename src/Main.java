import javax.sound.sampled.Line;
import java.nio.file.Paths;
import java.util.Scanner;
import java.nio.file.Path;
import java.io.IOException;
class Main {

    public static void main(String[] args)
    {
        int nodeID;

        int xCoord;
        int yCoord;
        String start = "Start";
        String end = "End";
        Node[] nodeRef = new Node[21];
        int idNumber;
        String [] lineArray = new String [21];
        Node startNode = new Node(256, "Start", 10, 40);
        Node endNode = new Node(1287, "End", 290, 160);
       try {

           Scanner sc = new Scanner(Paths.get("C:\\MazeP\\MazeProject\\sample_maze.nodes.txt"));

           while (sc.hasNextLine()) {

               String line = sc.nextLine();
               System.out.println(line);
              lineArray = line.split(",");


               System.out.println(line);


           }
       }
           catch (IOException e) {
               System.out.println("Error Getting file");
               throw new RuntimeException(e);



                   // nodeRef[0] = startNode;
                   // nodeRef[1] = endNode;




           }


    }

}