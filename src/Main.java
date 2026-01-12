import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        List<Alaplap> alaplapok = Alaplap.beolvas("Alaplap.txt");
        List<CPU> cpuk = CPU.beolvas("CPU.txt");
        List<RAM> ramok = RAM.beolvas("RAM.txt");
        List<PSU> psuk = PSU.beolvas("PSU.txt");
        List<GPU> gpuk = GPU.beolvas("GPU.txt");
        List<Hattertar> hattertarak = Hattertar.beolvas("Hattertar.txt");
        List<Gephaz> gephazak = Gephaz.beolvas("Gephaz.txt");

        List<RAM>szg1ramok = new ArrayList<>();
        szg1ramok.add(ramok.get(1));

        List<Hattertar>szg1hattertarak = new ArrayList<>();
        szg1hattertarak.add(hattertarak.get(0));


        Szamitogep szg1 = new Szamitogep(gephazak.get(19),
                alaplapok.get(0),
                psuk.get(0),
                cpuk.get(0),
                szg1ramok,
                gpuk.get(7),
                szg1hattertarak,
                0
        );
        szg1.setMunkaDij();

        System.out.println(szg1.szamitogepKoltseg());
        System.out.println(szg1.szamitogepAr());
        System.out.println(szg1.szamitogepEllenorzese());




    }
}