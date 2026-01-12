import java.io.*;
import java.util.*;

public class Gephaz extends Hardver {

    private String formatum;
    private String meret;
    private int ventilatorDb;

    public Gephaz(String nev, int beszerzesiAr, int eladasiAr, String gyarto,
                  int raktar, String formatum, String meret, int ventilatorDb) {
        super(nev, beszerzesiAr, eladasiAr, gyarto, raktar);
        this.formatum = formatum;
        this.meret = meret;
        this.ventilatorDb = ventilatorDb;
    }

    public String getFormatum() {
        return formatum;
    }

    public int[] getMeretTomb() {
        String[] t = meret.split("x");
        return new int[]{
                Integer.parseInt(t[0]),
                Integer.parseInt(t[1]),
                Integer.parseInt(t[2])
        };
    }

    public static List<Gephaz> beolvas(String fajlnev) {
        List<Gephaz> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fajlnev))) {
            String sor;
            while ((sor = br.readLine()) != null) {
                String[] t = sor.split(";");
                lista.add(new Gephaz(
                        t[0],
                        Integer.parseInt(t[1]),
                        Integer.parseInt(t[2]),
                        t[3],
                        Integer.parseInt(t[4]),
                        t[5],
                        t[6],
                        Integer.parseInt(t[7])
                ));
            }
        } catch (IOException e) {
            System.out.println("Gépház fájl hiba!");
        }
        return lista;
    }
}
