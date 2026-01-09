package h1;

public class Cell {
   private int indexRow;   //Zeilenindex gridarray 
   private int indexCol;  //Spaltenidex gridarray
   private boolean alive;
   private int numLivingNeighbors; 
   private boolean isAliveNextGen;
   
   public int getIndexRow() {
	   return indexRow;
   }
   public void setIndexRow(int neuerIndexRow) {
	   this.indexRow = neuerIndexRow;
   }
   
   
   public int getIndexCol() {
	   return indexCol;
   }
   public void setIndexCol(int neuerIndexCol) {
	   this.indexCol = neuerIndexCol;
   }
   
   
   public boolean getAlive() {
	   return alive;
   }
   public void setAlive(boolean a) {
	   this.alive = a;
   }
   
   
   public int getNumLivingNeighbors() {
	   return numLivingNeighbors;
   }
   public void setNumLivingNeighbors(int newNumberLivingNeighbors) {
	   this.numLivingNeighbors = newNumberLivingNeighbors;
   }
   
   
   public boolean getIsAliveNextGen() {
	   return isAliveNextGen;
   }
   public void setIsAliveNextGen(boolean newIsAliveNextGen) {
	   this.isAliveNextGen = newIsAliveNextGen;
   }
   
   
   public Cell(int indexRow, int indexCol, boolean alive) {
	   this.indexRow = indexRow;
	   this.indexCol = indexCol;
	   this.alive = alive;
   }
   public Cell(int indexRow, int indexCol) {
	   this.indexRow = indexRow;
	   this.indexCol = indexCol;
   }
   
   private void decideNextStatus() {
	   if (numLivingNeighbors >=2 && numLivingNeighbors <=3) {
		 isAliveNextGen= true;  
	   } else {
		 isAliveNextGen= false;
	   }
   }
   
   public void countLivingNeighbors(Cell[][]gridarray) {
	   int count=0;

	   int rows = gridarray.length;   //alle zeilen, indexRow nur ein index 
	   int cols = gridarray[0].length;  // alle Spalten, indexCol nur ein Index
	   for (int i= indexRow-1; i<= indexRow+1; i++) {
		   for( int j= indexCol-1; j<= indexCol+1; j++) {
			   if(i>=0 && i<rows) {        // Überprüfung des Wertebereichs (nicht drüber, nicht drunter)
			   if (j>=0 && j< cols) {      //(nicht links, nicht rechts)
				   if (!(i== indexRow)) {    //nur Nachbarn zählen 
				   if (!(j==indexCol)) {
					   if( gridarray[i][j].alive== true) {
						   count++;
					   }
				   }
				   }
			   }
			   }
		   }
	   
	   
	   
	   this.numLivingNeighbors =  count;
		   
	   }
	   decideNextStatus();
	   
   }
   
}
