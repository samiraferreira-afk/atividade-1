import java.util.Scanner;

public class Temperatura 
    public static double toFahrenheit (double c) {
        return (c * 9/5) + 32;
}

public static double toKelvin(double c) {
    return c + 273.15;
}

public static void main (String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Celsius: ");
    double celsius = sc.nextDouble();

    System.out.println("Celsius: " + celsius);
    System.out.println("Fahrenheit: " + toFarenheit(celsius));
    System.out.println("Kelvin: " + tokelvin(celsius));

    sc.close();

}