package es14dic;
import java.util.Scanner;
public class Cinema {
	
	private int spettatori;
	private int sinistra;
	private int centro;
	private int destra;
	private String bigliettiSinistra = "";
	private String bigliettiCentro = "";
	private String bigliettiDestra = "";
	
	Scanner inputNumeri = new Scanner(System.in);
	
	public void setSpettatori(int spettatori) {
		
		boolean ancora = true;
		
		do {
			
			if (spettatori <=300 && spettatori >0) {
				
				this.spettatori = spettatori;
				ancora = false;
				
			} else if (spettatori > 300) {
				
				int spettatoriFuori = spettatori - 300;
				
				this.spettatori = 300;
				
				System.out.println("Capienza massima raggiunta!" );
				System.out.println("Spettatori rimasti fuori: " + spettatoriFuori);
				
				ancora = false;
				
			} else {
				
				System.out.println("Numero di spettatori non valido");
				System.out.println("Inserisci nuovamente il numero: ");
				
				spettatori = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public int getSpettatori() {

	    return spettatori;
	}
	
	public int getCentro() {
		return centro;
	}
	
	public int getSinistra() {
		return sinistra;
	}
	
	public int getDestra() {
		return destra;
	}
	
	public String getBigliettiCentro() {
		return bigliettiCentro;
	}
	public void setBigliettiCentro(String bigliettiCentro) {
		
		this.bigliettiCentro = bigliettiCentro;
	}
	public String getBigliettiSinistra() {
		return bigliettiSinistra;
	}
	public void setBigliettiSinistra(String bigliettiSinistra) {
		
		this.bigliettiSinistra = bigliettiSinistra;
	}
	public String getBigliettiDestra() {
		return bigliettiDestra;
	}
	public void setBigliettiDestra(String bigliettiDestra) {
		
		this.bigliettiDestra = bigliettiDestra;
	}
	public void assegnaBiglietti(){
		
		for (int i = 1; i <= getSpettatori(); i++) {
			
			if (i % 3 == 1) {
				
				centro++;
				
				setBigliettiCentro(getBigliettiCentro() + i + " ");
			
			} else if (i % 3 == 2) {
				
				sinistra++;
				
				setBigliettiSinistra(getBigliettiSinistra() + i + " ");
				
			} else {
				
				destra++;
				
				setBigliettiDestra(getBigliettiDestra() + i + " ");
			}
		}
	}
}
