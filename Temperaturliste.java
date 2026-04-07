public class Temperaturliste {
    // value stored in this node
    private double temperatur;
    // reference to next node (use ASCII name)
    private Temperaturliste naechste;

    public Temperaturliste(double temperatur) {
        this.temperatur = temperatur;
        this.naechste = null;
    }

    // setter for next node
    public void setNaechste(Temperaturliste naechsteTemperatur) {
        this.naechste = naechsteTemperatur;
    }

    // getter for next node
    public Temperaturliste getNaechste() {
        return this.naechste;
    }

    public double getTemperatur() {
        return temperatur;
    }
}