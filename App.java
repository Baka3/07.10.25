import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        
        
            /*System.out.print("Geben Sie die aktuelle Temperatur ein: ");
            double wert1 = scanner.nextDouble();

            System.out.print("Geben Sie die nächste Temperatur ein: ");
            double wert2 = scanner.nextDouble(); */

            Temperaturliste liste = new Temperaturliste(7);
            Temperaturliste naechsteTemperatur = new Temperaturliste(54);
            liste.setNaechste(naechsteTemperatur);

            System.out.println("Aktuelle Temperatur: " + liste.getTemperatur());
            System.out.println("Nächste Temperatur: " + liste.getNaechste().getTemperatur());
        
        
    }
}
