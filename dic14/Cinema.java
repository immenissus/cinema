package dic14;



public class Cinema {


    private int totale;


    private int[] sinistra = new int[100];
    private int[] centro = new int[100];
    private int[] destra = new int[100];

    
    public void setTotale(int totale) {
        if (totale > 0 && totale <= 300) {
            this.totale = totale;
        }
    }

    
    public void assegnaPosti() {

        int a = 1;

        int s = 0;
        int c = 0;
        int d = 0;

        while (a <= totale) {

            if (a % 3 == 0) {
                sinistra[s] = a;
                s++;
            }
            if (a % 3 == 1) {
                centro[c] = a;
                c++;
            }
            else {
                destra[d] = a;
                d++;
            }

            a++;
        }

        
        System.out.print("Zona sinistra: ");

        for (int i = 0; i < s; i++) {
            System.out.print(sinistra[i] + " ");
        }

        
        System.out.print("\nZona centro: ");

        for (int i = 0; i < c; i++) {
            System.out.print(centro[i] + " ");
        }

      
        System.out.print("\nZona destra: ");

        for (int i = 0; i < d; i++) {
            System.out.print(destra[i] + " ");
        }

  
        System.out.println("\nAssegnati " + s + " posti a sinistra, "
                + c + " al centro, " + d + " a destra.");

        System.out.println("Totale " + totale + " spettatori.");
    }
}


