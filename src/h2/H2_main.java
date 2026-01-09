package h2;

public class H2_main {
	public static void main(String []args) {
     Feld feld= new Feld(boese, direction);
     Spielbrett spielbrett= new Spielbrett(brett, dim);
     Spielstein spielstein= new Spielstein(currentRow, currentCol, brett);
     
     System.out.println("Der Spielstein befindet sich auf dem Feld: " + Spielstein.getCurrentRow() + Spielstein.getCurrentCol() );
	}
}
