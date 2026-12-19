package project005;

/**
 *
 * @author cahyo
 */
public class Manager extends Pegawai {
    private double tunjangan;

    public Manager(String nama, double gaji, double tunjangan) {
        super(nama, gaji);
        this.tunjangan = tunjangan;
    }

    public double getTunjangan() {
        return tunjangan;
    }

    public void setTunjangan(double tunjangan) {
        this.tunjangan = tunjangan;
    }

    @Override
    public void tampilkanInfo() {
        double totalGaji = getGaji() + tunjangan;
        System.out.println("Nama Pegawai : " + getNama());
        System.out.println("Gaji         : " + getGaji());
        System.out.println("Tunjangan    : " + tunjangan);
        System.out.println("Total Gaji   : " + totalGaji);
    }
}
