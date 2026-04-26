// Menggunakan 3 parameter generic: T1 untuk NIM, T2 untuk Nama, T3 untuk Kelas
public class Mahasiswa<T1, T2, T3> {
    private T1 nim;
    private T2 name;
    private T3 clas;

    public void setNim(T1 nim) { this.nim = nim; }
    public T1 getNim() { return nim; }

    public void setName(T2 name) { this.name = name; }
    public T2 getName() { return name; }

    public void setClas(T3 clas) { this.clas = clas; }
    public T3 getClas() { return clas; }
}