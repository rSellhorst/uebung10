package p1;

public class Betrag {
     private int euro;
     private int cent;
     
     public int getEuro() {
    	 return euro;
     }
     final public void setEuro(int euro) {
    	   this.euro= euro;
     }
     public int getCent() {
    	 return cent;
     }
     public void setCent(int cent){
    	 for( int i=cent; i >=100;  ) {
    	    if(cent%100==0) {
    	      euro+= cent/100;
    		  cent= 0; 
    		 
    	    } else {
    	       euro+= cent/100;
    	       cent= cent%100;
    	    }
         }
    	 if(cent<=100) {
    		 this.cent= cent;
    	 }
     } 
     public Betrag(int euro, int cent) {
         this.euro= euro;
    	 this.cent= cent;
     }
     
}
