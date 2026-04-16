package NyilvantartoMain;

//filebeolvasáshoz
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Nyilvantarto {

    public static void main(String[] args) {

        //tomb -ujsagok tarolasara
        Ujsag[] ujsagok = new Ujsag[100];

        //ujsagbeolaso szamlalo
        int db = 0;

        try {
            //ujsagok.csv beolasasa.
            BufferedReader br = new BufferedReader(new FileReader("src/NyilvantartoMain/ujsagok.csv"));

            // altozo a beolasott sorhoz
            String sor;

            //Addig olvassuk, amig van benne sor
            while ((sor = br.readLine()) != null) {

                //sorok feldarabolasa
                String[] adatok = sor.split("-");

                String tipus = adatok[0].trim();

                String megnevezes = adatok[1].trim();
                String kiado = adatok[2].trim();

                //Ar szoegbol szamma alakitas
                int ar = Integer.parseInt(adatok[3].trim());

                //ujsag letrehozas
                if (tipus.equals("Ujsag")) {
                    ujsagok[db] = new Ujsag(megnevezes, kiado, ar);
                    db++;
                }

                //Napilap
                else if (tipus.equals("Napilap")) {
                    int hetiMegjelenes = Integer.parseInt(adatok[4].trim());

                    ujsagok[db] = new Napilap(megnevezes, kiado, ar, hetiMegjelenes);
                    db++;
                }

                //Hetilap
                else if (tipus.equals("Hetilap")) {
                    int hetNapja = Integer.parseInt(adatok[4].trim());

                    ujsagok[db] = new Hetilap(megnevezes, kiado, ar, hetNapja);
                    db++;
                }
            }

            //file olvasas bezaras
            br.close();

        } catch (IOException e) {
            //nincs meg a ile.
            System.out.println("Hiba a fajl olvasasakor.");
        }

        //ujsag db kiiratas
        System.out.println("Beolvasott ujsagok szama: " + db);

        System.out.println();
        System.out.println("Beolvasott ujsagok:");

        for (int i = 0; i < db; i++) {
            System.out.println(ujsagok[i]);
        }

        //4. feladat -hetilap kilistazas
        System.out.println();
        System.out.println("Hetilapok:");

        for (int i = 0; i < db; i++) {
            if (ujsagok[i] instanceof Hetilap) {
                System.out.println(ujsagok[i]);
            }
        }

        // 6. feladat altalanos ujsagok megszamlalasa
        int altalanosDb = 0;

        for (int i = 0; i < db; i++) {
            if (!(ujsagok[i] instanceof Napilap) && !(ujsagok[i] instanceof Hetilap)) {
                altalanosDb++;
            }
        }

        System.out.println();
        System.out.println("Altalanos ujsagok darabszama: " + altalanosDb);

        //5. feladat napilapok legalbb 6X
        System.out.println();
        System.out.println("Legalabb hatszor megjeleno napilapok:");

        for (int i = 0; i < db; i++) {
            if (ujsagok[i] instanceof Napilap) {
                Napilap n = (Napilap) ujsagok[i];

                if (n.getHetiMegjelenes() >= 6) {
                    System.out.println(n);
                }
            }
        }

        //7.feladat -legdragabb sajtotermek
         Ujsag legdragabb = ujsagok[0];

        for (int i = 1; i < db; i++) {
            if (ujsagok[i].getAr() > legdragabb.getAr()) {
                legdragabb = ujsagok[i];
            }
        }

        System.out.println();
        System.out.println("Legdragabb sajtotermek:");
        System.out.println("Megnevezes: " + legdragabb.getMegnevezes());
        System.out.println("Afa: " + legdragabb.afaTartalomSzamit());

        // 8.feladat - elso napilap
        System.out.println();
        System.out.println("Elso napilap neve es heti ara:");

        for (int i = 0; i < db; i++) {
            if (ujsagok[i] instanceof Napilap) {
                Napilap elsoNapilap = (Napilap) ujsagok[i];

                System.out.println("Megnevezes: " + elsoNapilap.getMegnevezes());
                System.out.println("Heti ar: " + elsoNapilap.hetiArkalkulacio());

                break;
            }
        }
    }
}