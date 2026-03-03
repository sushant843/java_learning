public class TemperatureConversion {
    public static void main(String[] args) {
        double celsius = 25.0;
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println("Celsius to Fahrenheit:");
        System.out.println(celsius + " °C = " + fahrenheit + " °F");
        double fahrenheit2 = 77.0;
        double celsius2 = (fahrenheit2 - 32) * 5/9;
        System.out.println("Fahrenheit to Celsius:");
        System.out.println(fahrenheit2 + " °F = " + celsius2 + " °C");
    }
}
