package Q1;
import java.util.Scanner;

class Temperature {

    private double celsius;

    Temperature() {
        celsius = 0;
    }

    Temperature(double c) {
        celsius = c;
    }

    double toCelsius() {
        return celsius;
    }

    double toFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    void setCelsius(double c) {
        celsius = c;
    }

    void setFahrenheit(double f) {
        celsius = (f - 32) * 5 / 9;
    }
}


public class Q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double c = sc.nextDouble();

        Temperature t = new Temperature(c);

        System.out.println("Temperature in Fahrenheit: " + t.toFahrenheit());
    }
}
