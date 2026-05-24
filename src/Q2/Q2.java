package Q2;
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

public class Q2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double f = sc.nextDouble();

        // Create object
        Temperature t = new Temperature();

        // Set Fahrenheit value
        t.setFahrenheit(f);

        // Display Celsius value
        System.out.println("Temperature in Celsius: " + t.toCelsius());
    }
}
