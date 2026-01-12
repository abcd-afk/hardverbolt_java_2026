import java.util.*;

public class Szamitogep {

    private Gephaz gephaz;
    private Alaplap alaplap;
    private PSU psu;
    private CPU cpu;
    private List<RAM> ramok;
    private GPU gpu;
    private List<Hattertar> hattertarak;
    private int munkadij;

    public Szamitogep(Gephaz gephaz, Alaplap alaplap, PSU psu, CPU cpu,
                      List<RAM> ramok, GPU gpu,
                      List<Hattertar> hattertarak, int munkadij) {
        this.gephaz = gephaz;
        this.alaplap = alaplap;
        this.psu = psu;
        this.cpu = cpu;
        this.ramok = ramok;
        this.gpu = gpu;
        this.hattertarak = hattertarak;
        this.munkadij = munkadij;
    }

    public void setMunkaDij() {
        this.munkadij = 15000;
    }

    public int szamitogepKoltseg() {
        int osszeg = gephaz.getBeszerzesiAr()
                + alaplap.getBeszerzesiAr()
                + psu.getBeszerzesiAr()
                + cpu.getBeszerzesiAr()
                + gpu.getBeszerzesiAr();

        for (RAM r : ramok) osszeg += r.getBeszerzesiAr();
        for (Hattertar h : hattertarak) osszeg += h.getBeszerzesiAr();

        return osszeg;
    }

    public int szamitogepAr() {
        int osszeg = gephaz.getEladasiAr()
                + alaplap.getEladasiAr()
                + psu.getEladasiAr()
                + cpu.getEladasiAr()
                + gpu.getEladasiAr()
                + munkadij;

        for (RAM r : ramok) osszeg += r.getEladasiAr();
        for (Hattertar h : hattertarak) osszeg += h.getEladasiAr();

        return osszeg;
    }

    public String szamitogepEllenorzese() {
        StringBuilder hibak = new StringBuilder();


        if (!alaplap.getFormatum().equals(gephaz.getFormatum())) {
            hibak.append("Az alaplap nem illik bele a gépházba!\n\n");
        }


        int[] g = gpu.getMeretTomb();
        int[] h = gephaz.getMeretTomb();

        if (g[0] > h[0] || g[1] > h[1] || g[2] > h[2]) {
            hibak.append("Az GPU nem fér bele a gépházba!\n\n");
        }


        for (RAM r : ramok) {
            if (r.getDdr() != alaplap.getDdr()) {
                hibak.append("Legalább egy ram nem illik az alaplapba!\n\n");
                break;
            }
        }

        if (hibak.length() == 0) {
            return "A konfiguráció teljesen kompatibilis.\n\n";
        }

        return hibak.toString();
    }
}
