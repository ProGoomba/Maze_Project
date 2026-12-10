import java.util.Scanner;
import java.io.IOException;

// JS: There seems to be confusion about Main.java versus Arcs.java. This one 
// has the code to get the names of arc and node files.  The other one has the draw code.
// They need to be combined, and pick one as your main. 

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

// JS: You would need to work harder on this prompt.  "Insert"?  Where am I inserting anything?
// That suggests something like a credit card reader.  What I am being asked to do is type the name
// of the file. Do I need to provide a path?  Where does the file need to be located?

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
// JS: This is unhelpful.  Okay, there was an error. What should the user do about it?
// The most common error would be the file located in the wrong place. Can you help the user fix that?
            System.out.println("ERROR file: "+ e.getMessage());
        }
    }

}