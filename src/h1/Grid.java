package h1;

public class Grid {
   
   private Cell[][] gridarray;
 
   
   public Cell[][] getCell() {
	   return gridarray;
   }
   public void setCell(Cell[][] neuesgridarray){
	   this.gridarray= neuesgridarray;
	 
   }
   public Grid(Cell[] cells, int gridRows, int gridCols) {
	   gridarray= new Cell[gridRows][gridCols];
	   
	   for (int i = 0; i < gridRows; i++) {
           for (int j = 0; j < gridCols; j++) {
               gridarray[i][j] = new Cell(i, j, false); //false= alle Zellen tot 
           }
	   }
	   for (Cell cellsalive : cells) {
           int r = cellsalive.getIndexRow();
           int c = cellsalive.getIndexCol();
           if (r >= 0 && r < gridRows && c >= 0 && c < gridCols) {
               gridarray[r][c].setAlive(true);   // Zellen auf lebendig setzen mit setter Veränderung
           }
       }
	   for (int i = 0; i < gridRows; i++) {
           for (int j = 0; j < gridCols; j++) {
               gridarray[i][j].countLivingNeighbors(gridarray);
           }
       }
   }
   
   public void computeNextGen(int n) {
	   int rows = gridarray.length;
       int cols = gridarray[0].length;

       for (int i = 0; i < rows; i++) {
           for (int j = 0; j < cols; j++) {
               gridarray[i][j].countLivingNeighbors(gridarray);
           }
       }

   }
   public void computeGeneration(int n) {
	   for (int i = 0; i < n; i++) {
	            computeNextGen(i);
	        }
	 
   }
}
