package h2;

public class Spielbrett {
    private Feld[][] brett;
    private int dim;
    
    public Feld[][] getBrett(){
         return brett;
    }
    public void setBrett(Feld[][] neuesFeldbrett) {
    	this.brett = neuesFeldbrett;
    }
    
    public int getDim() {
    	return dim;
    }
    public void setDim(int neudim) {
    	this.dim = neudim;
    }
    
    public Spielbrett(int dim) {
    	this.dim= dim;
    	this.brett= new Feld[dim][dim];
    }
    
    
}
