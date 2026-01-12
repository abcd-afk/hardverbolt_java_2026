import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Hattertar extends Hardver
{
    String tipus;
    String foglalat;
    int meret;
    double irasiSeb;
    double olvasasiSeb;

    public Hattertar(String nev, int beszerzesiAr, int eladasiAr, String gyarto, int dbRaktaron, String tipus, String foglalat, int meret, double irasiSeb, double olvasasiSeb)
    {
        super(nev, beszerzesiAr, eladasiAr, gyarto, dbRaktaron);
        this.tipus = tipus;
        this.foglalat = foglalat;
        this.meret = meret;
        this.irasiSeb = irasiSeb;
        this.olvasasiSeb = olvasasiSeb;
    }

    public static List<Hattertar> beolvas(String path)
    {
        File fajl = new File(path);
        try
        {
            Scanner sc = new Scanner(fajl);
            List<Hattertar> hattertarLista = new ArrayList<>();

            while(sc.hasNextLine())
            {
                String[] spliteles = sc.nextLine().split(";");
                //hardver
                String nev = spliteles[0];
                int beszerzesiAr = Integer.parseInt(spliteles[1]);
                int eladasiAr = Integer.parseInt(spliteles[2]);
                String gyarto = spliteles[3];
                int dbRaktaron = Integer.parseInt(spliteles[4]);
                //hattertar specifikus
                String tipus = spliteles[5];
                String foglalat = spliteles[6];
                int meret = Integer.parseInt(spliteles[7]);
                double irasiSeb = Double.parseDouble(spliteles[8]);
                double olvasasiSeb = Double.parseDouble(spliteles[9]);

                hattertarLista.add(new Hattertar(
                        nev,
                        beszerzesiAr,
                        eladasiAr,
                        gyarto,
                        dbRaktaron,
                        tipus,
                        foglalat,
                        meret,
                        irasiSeb,
                        olvasasiSeb));
            }
            return hattertarLista;
        }
        catch (FileNotFoundException e)
        {
            System.out.println("A Hattertar fájl nem létezik:");
            System.out.println(e.getMessage());
            return new ArrayList<Hattertar>();
        }
    }
}
