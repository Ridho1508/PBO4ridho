public class MahasiswaAktif extends Person implements AksiData {
    private String nim;

    public MahasiswaAktif(String nama, String nim) {
        super(nama);
        this.nim = nim;
    }

    @Override
    public void role() {
        System.out.println("Role: Mahasiswa Aktif");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("NIM: " + nim + " | Nama: " + getNama());
    }
}