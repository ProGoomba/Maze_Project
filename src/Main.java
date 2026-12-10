import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Insert nodes file: ");
        String nodeFile = sc.nextLine();

        System.out.print("Insert arcs file: ");
        String arcFile = sc.nextLine();

        try {


            Maze maze = new Maze(nodeFile, arcFile);

            System.out.println("\nNodes:");
            maze.printNodes();

            System.out.println("\nArcs:");
            maze.printArcs();


        } catch (IOException e) {

            System.out.println("ERROR file: "+ e.getMessage());
        }
    }

}