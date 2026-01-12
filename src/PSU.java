import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PSU extends Hardver
{
    int aramEllatas;
    String ertekeles;

    public PSU(String nev, int beszerzesiAr, int eladasiAr, String gyarto, int dbRaktaron, int aramEllatas, String ertekeles)
    {
        super(nev, beszerzesiAr, eladasiAr, gyarto, dbRaktaron);
        this.aramEllatas = aramEllatas;
        this.ertekeles = ertekeles;
    }

    public static List<PSU> beolvas(String path)
    {
        File fajl = new File(path);
        try
        {
            Scanner sc = new Scanner(fajl);
            List<PSU> psuLista = new ArrayList<>();

            while(sc.hasNextLine())
            {
                String[] spliteles = sc.nextLine().split(";");
                //hardver
                String nev = spliteles[0];
                int beszerzesiAr = Integer.parseInt(spliteles[1]);
                int eladasiAr = Integer.parseInt(spliteles[2]);
                String gyarto = spliteles[3];
                int dbRaktaron = Integer.parseInt(spliteles[4]);
                //psu specifikus
                int aramEllatas = Integer.parseInt(spliteles[5]);
                String ertekeles = spliteles[6];

                psuLista.add(new PSU(
                        nev,
                        beszerzesiAr,
                        eladasiAr,
                        gyarto,
                        dbRaktaron,
                        aramEllatas,
                        ertekeles));
            }
            return psuLista;
        }
        catch (FileNotFoundException e)
        {
            System.out.println("A PSU fájl nem létezik:");
            System.out.println(e.getMessage());
            return new ArrayList<PSU>();
        }
    }
}
