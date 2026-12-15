
package dic14;

import java.util.ArrayList;

public class Cinema {

    private int totale;

    private ArrayList<Integer> sinistra = new ArrayList<>();
    private ArrayList<Integer> centro = new ArrayList<>();
    private ArrayList<Integer> destra = new ArrayList<>();

    // Setter
    public void setTotale(int totale) {

        if (totale >= 0 && totale <= 300) {
            this.totale = totale;
        } else {
            System.out.println("Errore: numero non valido!");
        }
    }

    // Metodi per aggiungere i biglietti
    public void aggiungiSinistra(int numero) {
        sinistra.add(numero);
    }

    public void aggiungiCentro(int numero) {
        centro.add(numero);
    }

    public void aggiungiDestra(int numero) {
        destra.add(numero);
    }

    // Getter: restituiscono una copia delle liste
    public ArrayList<Integer> getSinistra() {
        return new ArrayList<>(sinistra);
    }

    public ArrayList<Integer> getCentro() {
        return new ArrayList<>(centro);
    }

    public ArrayList<Integer> getDestra() {
        return new ArrayList<>(destra);
    }

    // Assegnazione dei biglietti
    public void assegnaPosti() {

        int a = 1;

        while (a <= totale) {

            if (a % 3 == 0) {
                aggiungiSinistra(a);
            }
            else if (a % 3 == 1) {
                aggiungiCentro(a);
            }
            else {
                aggiungiDestra(a);
            }

            a++;
        }
    }

    // Stampa dei risultati
    public void stampa() {

        System.out.println("Zona sinistra: " + sinistra);
        System.out.println("Zona centrale: " + centro);
        System.out.println("Zona destra: " + destra);

        System.out.println("Assegnati "
                + sinistra.size() + " posti a sinistra, "
                + centro.size() + " al centro, "
                + destra.size() + " a destra.");

        System.out.println("Totale " + totale + " spettatori.");
    }
}
