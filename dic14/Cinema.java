package dic14;

public class Cinema {

    private int totale;

    private int[] sinistra;
    private int[] centro;
    private int[] destra;

    public void setTotale(int totale) {
        if (totale >= 0 && totale <= 300) {
            this.totale = totale;

            int sp = totale / 3 ;
            int cp = totale / 3 ;
            int dp = totale / 3 ;

            if (totale % 3 >= 1) {
                cp++;
            }

            if (totale % 3 == 2) {
                dp++;
            }

            sinistra = new int[sp];
            centro = new int[cp];
            destra = new int[dp];

        } else {
            System.out.println("Errore");
        }
    }

    public int[] getSinistra() {
        return sinistra;
    }
    public int[] getCentro() {
        return centro;
    }

    public int[] getDestra() {
        return destra;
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
            else if (a % 3 == 1) {
                centro[c] = a;
                c++;
            }
            else {
                destra[d] = a;
                d++;
            }

            a++;
        }
    }

    public void stampa() {

        System.out.print("Zona sinistra: ");
        for (int i = 0; i < sinistra.length; i++) {
            System.out.print(sinistra[i] + " ");
        }

        System.out.print("\nZona centrale: ");
        for (int i = 0; i < centro.length; i++) {
            System.out.print(centro[i] + " ");
        }

        System.out.print("\nZona destra: ");
        for (int i = 0; i < destra.length; i++) {
            System.out.print(destra[i] + " ");
        }

        System.out.println("\nTotale spettatori: " + totale);
    }
}
