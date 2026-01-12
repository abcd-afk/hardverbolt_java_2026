import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CPU extends Hardver
{
    float baseClock;
    float boostClock;
    int fogyasztas;
    float cache;
    String foglalat;

    public CPU(String nev, int beszerzesiAr, int eladasiAr, String gyarto, int dbRaktaron, float baseClock, float boostClock, int fogyasztas, float cache, String foglalat)
    {
        super(nev, beszerzesiAr, eladasiAr, gyarto, dbRaktaron);
        this.baseClock = baseClock;
        this.boostClock = boostClock;
        this.fogyasztas = fogyasztas;
        this.cache = cache;
        this.foglalat = foglalat;
    }

    public static List<CPU> beolvas(String path)
    {
        File fajl = new File(path);
        try
        {
            Scanner sc = new Scanner(fajl);
            List<CPU> cpuLista = new ArrayList<>();

            while(sc.hasNextLine())
            {
                String[] spliteles = sc.nextLine().split(";");

                //hardver
                String nev = spliteles[0];
                int beszerzesiAr = Integer.parseInt(spliteles[1]);
                int eladasiAr = Integer.parseInt(spliteles[2]);
                String gyarto = spliteles[3];
                int dbRaktaron = Integer.parseInt(spliteles[4]);
                //CPU specifikus
                float baseClock = Float.parseFloat(spliteles[5]);
                float boostClock = Float.parseFloat(spliteles[6]);
                int fogyasztas = Integer.parseInt(spliteles[7]);
                float cache = Float.parseFloat(spliteles[8]);
                String foglalat = spliteles[9];

                cpuLista.add(new CPU(
                        nev,
                        beszerzesiAr,
                        eladasiAr,
                        gyarto,
                        dbRaktaron,
                        baseClock,
                        boostClock,
                        fogyasztas,
                        cache,
                        foglalat));
            }
            return cpuLista;
        }
        catch (FileNotFoundException e)
        {
            System.out.println("A CPU fájl nem létezik:");
            System.out.println(e.getMessage());
            return new ArrayList<CPU>();
        }
    }
}