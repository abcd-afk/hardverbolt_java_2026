import java.io.*;
import java.util.*;

public class Alaplap extends Hardver {

    private String formatum;   // ATX, mATX
    private String socket;     // AM4, LGA1700
    private int m2Db;
    private int chipset;
    private int ddr;

    public Alaplap(String nev, int beszerzesiAr, int eladasiAr, String gyarto,
                   int raktar, String formatum, String socket,
                   int m2Db, int chipset, int ddr) {

        super(nev, beszerzesiAr, eladasiAr, gyarto, raktar);
        this.formatum = formatum;
        this.socket = socket;
        this.m2Db = m2Db;
        this.chipset = chipset;
        this.ddr = ddr;
    }


    public String getFormatum() {
        return formatum;
    }


    public int getDdr() {
        return ddr;
    }

    public String getSocket() {
        return socket;
    }

    public static List<Alaplap> beolvas(String fajlnev) {
        List<Alaplap> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fajlnev))) {
            String sor;
            while ((sor = br.readLine()) != null) {
                String[] t = sor.split(";");
                lista.add(new Alaplap(
                        t[0],
                        Integer.parseInt(t[1]),
                        Integer.parseInt(t[2]),
                        t[3],
                        Integer.parseInt(t[4]),
                        t[5],
                        t[6],
                        Integer.parseInt(t[7]),
                        Integer.parseInt(t[8]),
                        Integer.parseInt(t[9])
                ));
            }
        } catch (IOException e) {
            System.out.println("Alaplap fájl hiba!");
        }

        return lista;
    }
}
