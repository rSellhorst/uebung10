package h2;

public class Feld {
   private boolean boese;
   private char direction;
   
   public boolean getBoese(){
	   return boese;
   }
   public void setBoese(boolean boeseNeu) {
	   this.boese = boeseNeu;
   }
   public char getDirection() {
	   return direction;
   }
   public void setDirection(char newDirection) {
	   this.direction= newDirection;
   }
   
   
   public Feld(boolean boese, char direction) {
	   this.boese = boese;
	   this.direction = direction; 
   }
}
