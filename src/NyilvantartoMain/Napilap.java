package NyilvantartoMain;

// Napilap osztaly, az Ujsag leszarmazottja
public class Napilap extends Ujsag {
    private int hetiMegjelenes;

    public Napilap(String megnevezes, String kiado, int ar, int hetiMegjelenes) {
        super(megnevezes, kiado, ar);
        this.hetiMegjelenes = hetiMegjelenes;
    }

    public int getHetiMegjelenes() {
        return hetiMegjelenes;
    }

    @Override
    protected int hetiDarabszam() {
        return hetiMegjelenes;
    }

    @Override
    public String toString() {
        return "Napilap: " + getMegnevezes()
                + ", kiado: " + getKiado()
                + ", ar: " + getAr()
                + ", heti megjelenes: " + hetiMegjelenes;
    }
}