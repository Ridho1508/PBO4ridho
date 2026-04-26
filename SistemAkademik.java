import java.util.ArrayList;

// Generic Class untuk menampung data apa saja (T)
public class SistemAkademik<T> {
    private ArrayList<T> daftarData = new ArrayList<>(); // Collection

    public void tambahData(T data) {
        daftarData.add(data);
    }

    public void lihatSemua() {
        for (T item : daftarData) {
            if (item instanceof AksiData) {
                ((AksiData) item).tampilkanInfo();
            }
        }
    }

    public static void main(String[] args) {
        // Implementasi
        SistemAkademik<MahasiswaAktif> app = new SistemAkademik<>();
        
        app.tambahData(new MahasiswaAktif("Ferdi", "1102020"));
        app.tambahData(new MahasiswaAktif("Andi", "1102021"));

        System.out.println("=== DATA MAHASISWA ===");
        app.lihatSemua();
    }
}