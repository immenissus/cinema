package dic14;



import java.util.Scanner;

public class CinemaTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci il numero di spettatori:");
        int totale = input.nextInt();

        Cinema cinema = new Cinema();

        cinema.setTotale(totale);

        cinema.assegnaPosti();

        cinema.stampa();

        input.close();
    }
}

