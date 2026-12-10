public class Arc {
   // String [] arcArray = new String [21];

   // JS: It is rarely a good idea to have data be public.  These data members should have been private. 
   // You don't want "the public" to be able to change them randomly!

    // JS: Please be consistent in your style for names. Compare the use (or non-use) of _ and capitalization
    // in the variable names of this class. This inconsistency will drive someone crazy trying to read your code.  
    public double arc_Value;
   
    // JS: Why would this have a y coordinate?   
    public double yCoordinate;
    public int node_id1;
    public int node_id2;

    // JS: Please format all code nicely.  You want the code in each method to be indented, and for there
    // to be blank lines (which I inserted above) for readability. The computer does not care, but humans do!
    public Arc (int iD1, int iD2, double arcCoordinate){
    this.arc_Value = arcCoordinate;
    this.node_id1 = iD1;
    this.node_id2 = iD2;
    }
}
