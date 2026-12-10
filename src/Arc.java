public class Arc {
   // String [] arcArray = new String [21];
    public double arc_Value;
    public double yCoordinate;
    public int node_id1;
    public int node_id2;
    public Arc (int iD1, int iD2, double arcCoordinate){
    this.arc_Value = arcCoordinate;
    this.node_id1 = iD1;
    this.node_id2 = iD2;
    }
}
