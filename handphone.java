public class HandPhone {
    String jenis_hp;
    int tahun_pembuatan;

    // setter
    public void setDataHP(String jenis_hp, int tahun_pembuatan) {
        this.jenis_hp = jenis_hp;
        this.tahun_pembuatan = tahun_pembuatan;
    }

    // getter jenis
    public String getJenisHP() {
        return jenis_hp;
    }

    // getter tahun
    public int getTahunPembuatan() {
        return tahun_pembuatan;
    }

    public static void main(String[] args) {
        HandPhone hp = new HandPhone();

        hp.setDataHP("Samsung", 2022);

        System.out.println(hp.getJenisHP());
        System.out.println(hp.getTahunPembuatan());
    }
}