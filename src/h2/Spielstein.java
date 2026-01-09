package h2;

public class Spielstein {
    private int currentRow;
    private int currentCol;
    private Spielbrett brett;
    
    public int getCurrentRow() {
    	return currentRow;
    }
    public void setCurrentRow(int newCurrentRow) {
    	this.currentRow = newCurrentRow;
    }
    public int getCurrentCol() {
    	return currentCol;
    }
    public void setCurrentCol(int newCurrentCol) {
    	this.currentCol= newCurrentCol;
    }
    public Spielbrett getBrett(){
    	return brett;
    }
    public void setBrett(Spielbrett neuesBrett) {
    	this.brett = neuesBrett;
    }
    
    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
    	this.currentRow= indexRow;
    	this.currentCol= indexCol;
    	this.brett= brett;
    }
    
    Feld feld = brett.getBrett()[currentRow][currentCol];
    char direction = feld.getDirection();
    int dim = brett.getDim();
    
    private boolean movesOut() {
       if(direction=='U' && currentRow==0) {
    	   return true;
       } else if ( direction=='D' && currentRow== dim+1) {
    	   return true;
       } else if (direction=='L' && currentCol==0) {
    	   return true;
       } else if (direction=='R' && currentCol== dim+1) {
    	   return true;
       } else {
    	   return false;
       }
    }
    
    
    public void go(int n) {
         Feld feld= brett.getBrett()[currentRow][currentCol];
         char direction= feld.getDirection();
         int newRow= currentRow;
     	 int newCol= currentCol;
         
         for(int i=0; i<n; i++) {
            if(feld.getBoese()== false) {
    	       switch(direction) {
    	          case 'U': 
    		          newRow--;
    		          break; 
    	          case 'D':
    		          newRow++;
    		          break;
    	          case 'L':
    		          newCol--;
    		          break;
    	          case 'R':
    		          newCol++;
    		          break;
    	          default: continue;
    	        }
    	    } else if(n==0) {
    	    	currentRow= currentRow;
    	    	currentCol= currentCol;
    	    } else {
    	    	break;
    	    }
            if(newRow>=0 && newRow<= dim) {
            	if (newCol>=0 && newCol<= dim){
            		currentRow= newRow;
            		currentCol= newCol;
            	}
            }
         }
    }
    
 
}
