package overloading;
// Kelas publik Calculator Kalkulator dirancang untuk menunjukkan kemampuan Overloading Metode
public class Calculator {

    // Metode add() versi 1: Menambahkan dua bilangan bulat integer.
    public int add(int a, int b) {
        return a + b;
    }
    
    // Metode add() versi 2: Menambahkan dua bilangan desimal double.
    public double add(double a, double b) {
        return a + b;
    }
    
    // Metode add() versi 3: Menambahkan tiga bilangan bulat integer.
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
}
