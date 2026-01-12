public class Hardver {
    protected String nev;
    protected int beszerzesiAr;
    protected int eladasiAr;
    protected String gyarto;
    protected int raktar;

    public Hardver(String nev, int beszerzesiAr, int eladasiAr, String gyarto, int raktar) {
        this.nev = nev;
        this.beszerzesiAr = beszerzesiAr;
        this.eladasiAr = eladasiAr;
        this.gyarto = gyarto;
        this.raktar = raktar;
    }

    public int getBeszerzesiAr() {
        return beszerzesiAr;
    }

    public int getEladasiAr() {
        return eladasiAr;
    }
}
