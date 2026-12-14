package es14dic;
import java.util.Scanner;
public class CinemaTest {

	public static void main(String[] args) {
		Cinema mioCinema = new Cinema();
		Scanner inputNumeri = new Scanner(System.in);
		
		System.out.println("Inserisci il numero di spettatori: ");
		mioCinema.setSpettatori(inputNumeri.nextInt());
		mioCinema.assegnaBiglietti();
		
		System.out.println("Zona sinistra: " + mioCinema.getBigliettiSinistra());
		System.out.println("Zona centrale: " + mioCinema.getBigliettiCentro());
		System.out.println("Zona destra: " + mioCinema.getBigliettiDestra());
		
		System.out.println();
		
		System.out.println("Assegnati " + mioCinema.getSinistra() + " posti a sinistra, " + mioCinema.getCentro() + " posti al centro, " + mioCinema.getDestra() + " posti a destra;");
		System.out.println("totale " + mioCinema.getSpettatori() + " spettatori.");
		
		inputNumeri.close();
        System.exit(0);
	}

}
