import java.io.*;
import java.util.*;

public class RAM extends Hardver {

    private int meret;
    private int ddr;
    private double alapOrajel;
    private double maxOrajel;

    public RAM(String nev, int beszerzesiAr, int eladasiAr, String gyarto,
               int raktar, int meret, int ddr,
               double alapOrajel, double maxOrajel) {

        super(nev, beszerzesiAr, eladasiAr, gyarto, raktar);
        this.meret = meret;
        this.ddr = ddr;
        this.alapOrajel = alapOrajel;
        this.maxOrajel = maxOrajel;
    }


    public int getDdr() {
        return ddr;
    }

    public static List<RAM> beolvas(String fajlnev) {
        List<RAM> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fajlnev))) {
            String sor;
            while ((sor = br.readLine()) != null) {
                String[] t = sor.split(";");
                lista.add(new RAM(
                        t[0],
                        Integer.parseInt(t[1]),
                        Integer.parseInt(t[2]),
                        t[3],
                        Integer.parseInt(t[4]),
                        Integer.parseInt(t[5]),
                        Integer.parseInt(t[6]),
                        Double.parseDouble(t[7]),
                        Double.parseDouble(t[8])
                ));
            }
        } catch (IOException e) {
            System.out.println("RAM fájl hiba!");
        }

        return lista;
    }
}
