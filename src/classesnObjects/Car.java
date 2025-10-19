package classesnObjects;
// Kelas publik 'Car' mendefinisikan sebuah blueprint untuk membuat objek mobil.
public class Car {
    // Variabel Anggota (Fields / Properties)
    private String brand;
    private String model;
    private int year;
    // Baris ini menyalin nilai dari parameter ke variabel anggota objek.
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
    public String getCarInfo() {
        // // Menggunakan String.format untuk membuat string output yang rapi
        return String.format("%s %s (%d)", this.brand, this.model, this.year);
    }
}
