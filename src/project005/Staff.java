package project005;

/**
 *
 * @author cahyo
 */
public class Staff extends Pegawai {
    private int lemburJam;
    private double upahLembur;

    public Staff(String nama, double gaji, int lemburJam, double upahLembur) {
        super(nama, gaji);
        this.lemburJam = lemburJam;
        this.upahLembur = upahLembur;
    }

    public int getLemburJam() {
        return lemburJam;
    }

    public void setLemburJam(int lemburJam) {
        this.lemburJam = lemburJam;
    }

    public double getUpahLembur() {
        return upahLembur;
    }

    public void setUpahLembur(double upahLembur) {
        this.upahLembur = upahLembur;
    }

    @Override
    public void tampilkanInfo() {
        double totalGaji = getGaji() + (lemburJam * upahLembur);
        System.out.println("Nama Pegawai : " + getNama());
        System.out.println("Gaji         : " + getGaji());
        System.out.println("Jam Lembur   : " + lemburJam);
        System.out.println("Upah Lembur  : " + upahLembur);
        System.out.println("Total Gaji   : " + totalGaji);
    }
}
