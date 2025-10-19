package encapsulation;
// Kelas publik Student mendefinisikan sebuah blueprint untuk objek siswa.
public class Student {
    private String name;
    private int age;

    // Konstruktor publik untuk kelas Student.
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Metode publik Getter untuk membaca mengambil nilai dari name.
    public String getName() {
        return this.name;
    }
    
    // Metode publik Getter untuk membaca mengambil nilai dari age.
    public int getAge() {
        return this.age;
    }
    
    // Metode publik Setter untuk MENGUBAH nilai dari age.
    public void setAge(int age) {
        this.age = age;
    }
    
}
