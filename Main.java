import java.util.ArrayList;
import java.util.ArrayDeque;

// ==========================================
// BAGIAN 1 & 3: KONSEP CLASS, GENERIC & OOP
// ==========================================

// Interface (Syarat Project)
interface AksiData {
    void tampilkanInfo();
}

// Abstract Class (Encapsulation & Inheritance)
abstract class Person {
    private String nama; 
    public Person(String nama) { this.nama = nama; }
    public String getNama() { return nama; }
    public abstract void role(); 
}

// Generic Class (Jawaban Soal Nomor 1)
class Mahasiswa<T1, T2, T3> extends Person implements AksiData {
    private T1 nim;
    private T3 clas;

    public Mahasiswa(T2 nama, T1 nim, T3 clas) {
        super((String) nama); // Casting ke String untuk constructor Person
        this.nim = nim;
        this.clas = clas;
    }

    // Method untuk memenuhi syarat soal nomor 1
    public void setNim(T1 nim) { this.nim = nim; }
    public T1 getNim() { return nim; }
    public void setName(T2 name) { super.setNama((String) name); }
    public String getName() { return super.getNama(); }
    public void setClas(T3 clas) { this.clas = clas; }
    public T3 getClas() { return clas; }

    @Override
    public void role() { System.out.println("Role: Mahasiswa"); }

    @Override
    public void tampilkanInfo() {
        System.out.println("NIM: " + nim + " | Nama: " + getNama() + " | Kelas: " + clas);
    }
}

// ==========================================
// BAGIAN UTAMA: RUNNING SEMUA TUGAS
// ==========================================

public class Main {
    public static void main(String[] args) {
        
        System.out.println("=== JAWABAN NOMOR 1 (Generic Class) ===");
        // Membuat object sesuai permintaan soal gambar
        Mahasiswa<String, String, Integer> m = new Mahasiswa<>("Ferdi", "1102020", 21);
        // Kita timpa nilainya menggunakan setter sesuai di gambar
        m.setNim("1102020");
        m.setName("Ferdi");
        m.setClas(21);
        
        System.out.println(m.getNim());
        System.out.println(m.getName());
        System.out.println(m.getClas());


        System.out.println("\n=== JAWABAN NOMOR 2 (Collection) ===");
        // ArrayList
        ArrayList<String> list = new ArrayList<>();
        list.add("Data 1");
        list.add("Data 2");
        System.out.println("ArrayList: " + list);

        // ArrayDeque
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.addFirst("Antrian Depan");
        deque.addLast("Antrian Belakang");
        System.out.println("ArrayDeque: " + deque);


        System.out.println("\n=== JAWABAN NOMOR 3 (Project Implementation) ===");
        // Menggunakan Generic Collection untuk menampung object Mahasiswa
        ArrayList<Mahasiswa<String, String, Integer>> daftarKampus = new ArrayList<>();
        
        daftarKampus.add(m);
        daftarKampus.add(new Mahasiswa<>("Budi", "1102025", 22));

        for (Mahasiswa<String, String, Integer> mhs : daftarKampus) {
            mhs.tampilkanInfo(); // Memanggil method dari Interface
            mhs.role();          // Memanggil method dari Abstract Class
        }
    }
}