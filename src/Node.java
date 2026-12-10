
// JS: Same comments as for the Arc class apply here.
// Definitely good that you got rid of the array of Strings. 
// But please delete it, don't just comment it out.  
public class Node {
   public int Id;
   public String status;
   public int xCoordinate;
   public int yCoordinate;
    //String [] nodeArray = new String [21];
    public Node (int Id, int xCoordinate, int yCoordinate){
        this.Id = Id;
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;

    }

}
