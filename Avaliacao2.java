import java.util.Scanner;
public class Avaliacao2 {
        
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            System.out.print("Informe a temperatura local atual: ");
            double temperaturaCelsius = entrada.nextDouble();
            System.out.println("\nTemperatura em Celsius: " + temperaturaCelsius);

            double temperaturaFahrenheit = (temperaturaCelsius * 9/5) + 32;
            System.out.println("Temperatura em Fahrenheit: " + temperaturaFahrenheit + " °F");

            double temperaturaKelvin = temperaturaCelsius + 273.15;
            System.out.println("Temperatura em Kelvin: " + temperaturaKelvin + " K");
        }
    }
