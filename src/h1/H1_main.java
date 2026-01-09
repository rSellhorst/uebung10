package h1;

public class H1_main {
     
	public static void main(String[] args) {
		Cell cells= new Cell(indexRow, indexCol, alive);
		Grid grid= new Grid(cells, gridRow, gridCol);
		int Generation= grid.computeNextGen();
		
		Cell[][] array = grid.getCell();
		
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                System.out.print(array[i][j].getAlive());
            }
        }
        
	}
}
