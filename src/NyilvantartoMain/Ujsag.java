package NyilvantartoMain;
//Ososztaly
public class Ujsag {
    private String megnevezes;
    private String kiado;
    private int ar;

    public Ujsag(String megnevezes, String kiado, int ar) {
        this.megnevezes = megnevezes;
        this.kiado = kiado;
        this.ar = ar;
    }

    public String getMegnevezes() {
        return megnevezes;
    }

    public String getKiado() {
        return kiado;
    }

    public int getAr() {
        return ar;
    }
//AfaSzamitas
    public double afaTartalomSzamit() {
        return ar * 0.05;
    }

    protected int hetiDarabszam() {
        return 1;
    }
//hetiArkalkulaccio
    public final int hetiArkalkulacio() {
        return ar * hetiDarabszam();
    }

    @Override
    public String toString() {
        return "Ujsag: " + megnevezes +
                ", kiado: " + kiado +
                ", ar: " + ar;
    }
}