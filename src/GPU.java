import java.io.*;
import java.util.*;

public class GPU extends Hardver {

    private int alapOrajel;
    private int boostOrajel;
    private int memoria;
    private int memoriaTipus;
    private int fogyasztas;
    private String meret;

    public GPU(String nev, int beszerzesiAr, int eladasiAr, String gyarto,
               int raktar, int alapOrajel, int boostOrajel,
               int memoria, int memoriaTipus, int fogyasztas, String meret) {
        super(nev, beszerzesiAr, eladasiAr, gyarto, raktar);
        this.alapOrajel = alapOrajel;
        this.boostOrajel = boostOrajel;
        this.memoria = memoria;
        this.memoriaTipus = memoriaTipus;
        this.fogyasztas = fogyasztas;
        this.meret = meret;
    }

    public int[] getMeretTomb() {
        String[] t = meret.split("x");
        return new int[]{
                (int) Double.parseDouble(t[0]),
                (int) Double.parseDouble(t[1]),
                (int) Double.parseDouble(t[2])
        };
    }

    public static List<GPU> beolvas(String fajlnev) {
        List<GPU> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fajlnev))) {
            String sor;
            while ((sor = br.readLine()) != null) {
                String[] t = sor.split(";");
                lista.add(new GPU(
                        t[0],
                        Integer.parseInt(t[1]),
                        Integer.parseInt(t[2]),
                        t[3],
                        Integer.parseInt(t[4]),
                        Integer.parseInt(t[5]),
                        Integer.parseInt(t[6]),
                        Integer.parseInt(t[7]),
                        Integer.parseInt(t[8]),
                        Integer.parseInt(t[9]),
                        t[10]
                ));
            }
        } catch (IOException e) {
            System.out.println("GPU fájl hiba!");
        }
        return lista;
    }
}
