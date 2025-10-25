public class Pemain {
    private String nama;
    private int percobaan;
    private int batasTinggi;

    public Pemain(String nama, int batasTinggi) {
        this.nama = nama;
        this.batasTinggi = batasTinggi;
        this.percobaan = 0;
    }

    public String getNama() {
        return nama;
    }

    public int getPercobaan() {
        return percobaan;
    }

    public void tambahPercobaan() {
        percobaan++;
    }

    public int getBatasTinggi() {
        return batasTinggi;
    }
}
