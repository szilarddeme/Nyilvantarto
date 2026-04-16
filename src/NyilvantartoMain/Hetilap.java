package NyilvantartoMain;

// Hetilap osztaly, az Ujsag leszarmazottja
public class Hetilap extends Ujsag {
    private int hetNapja;

    public Hetilap(String megnevezes, String kiado, int ar, int hetNapja) {
        super(megnevezes, kiado, ar);
        this.hetNapja = hetNapja;
    }

    public int getHetNapja() {
        return hetNapja;
    }

    @Override
    public String toString() {
        return "Hetilap: " + getMegnevezes()
                + ", kiado: " + getKiado()
                + ", ar: " + getAr()
                + ", het napja: " + hetNapja;
    }
}