public abstract class Person {
    private String nama; // Encapsulation: private access

    public Person(String nama) { this.nama = nama; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    // Method abstract yang harus di-override (Polymorphism)
    public abstract void role(); 
}