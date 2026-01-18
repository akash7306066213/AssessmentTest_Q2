package Q2;

public class TemperatureTrendMonitor {

    public static void main(String[] args) {

        int[] temperatures = {72, 75, 78, 82, 91, 95, 88};
        int threshold = 90;

        int index = 0;

        while (index < temperatures.length) {

            if (temperatures[index] > threshold) {
                System.out.println("Danger Temperature Found!");
                System.out.println("Temperature: " + temperatures[index]);
                System.out.println("Position (Index): " + index);
                break;   // stop as soon as threshold is exceeded
            }

            index++;
        }
    }
}

