import java.util.ArrayList;
import java.util.ArrayDeque;

public class ContohCollection {
    public static void main(String[] args) {
        // ArrayList: Urut dan dinamis
        ArrayList<String> listMahasiswa = new ArrayList<>();
        listMahasiswa.add("Ferdi");
        listMahasiswa.add("Budi");

        // ArrayDeque: Antrean (Double Ended Queue)
        ArrayDeque<String> antrian = new ArrayDeque<>();
        antrian.addFirst("Antrian 1");
        antrian.addLast("Antrian 2");

        System.out.println("List: " + listMahasiswa);
        System.out.println("Antrian: " + antrian);
    }
}