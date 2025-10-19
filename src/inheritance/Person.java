package inheritance;

public class Person {
    private String name;
    private int age;

    // Konstruktor publik untuk kelas Person.
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Metode publik untuk mendapatkan informasi dasar tentang Person.
    public String getInfo() {
        return this.name + " (" + this.age + " years old)";
    }
    
}
