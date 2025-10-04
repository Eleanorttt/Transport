import java.util.*;
import java.text.DecimalFormat;

abstract class Transport {
    private final String name;
    private double speedKmh;   // км/год
    private double distanceKm; // км

    protected Transport(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public double getSpeedKmh() { return speedKmh; }
    public double getDistanceKm() { return distanceKm; }

    public void setSpeedKmh(double speedKmh) {
        if (speedKmh <= 0) throw new IllegalArgumentException("Швидкість має бути > 0.");
        this.speedKmh = speedKmh;
    }

    public void setDistanceKm(double distanceKm) {
        if (distanceKm <= 0) throw new IllegalArgumentException("Дистанція має бути > 0.");
        this.distanceKm = distanceKm;
    }

    /** Час у годинах для проходження дистанції */
    public double computeTimeHours() {
        return distanceKm / speedKmh;
    }
}

class Car extends Transport {
    public Car() { super("Автомобіль"); }
}

class Bicycle extends Transport {
    public Bicycle() { super("Велосипед"); }
}

class Airplane extends Transport {
    public Airplane() { super("Літак"); }
}

public class Main {
    public static void main(String[] args) {
        List<Transport> fleet = Arrays.asList(
                new Car(),
                new Bicycle(),
                new Airplane()
        );

        Scanner sc = new Scanner(System.in);
        System.out.println("Введи швидкість (км/год) і дистанцію (км) для кожного транспорту.");
        System.out.println("Підказка: використовуй крапку для дробової частини (наприклад, 65.5)\n");

        for (Transport t : fleet) {
            double v = readPositive(sc, "Швидкість для \"" + t.getName() + "\" (км/год): ");
            double d = readPositive(sc, "Дистанція для \"" + t.getName() + "\" (км): ");

            t.setSpeedKmh(v);
            t.setDistanceKm(d);
            System.out.println();
        }

        // Вивід
        System.out.println("──────── Результати ────────");
        System.out.printf("%-12s | %10s | %10s | %15s%n",
                "Транспорт", "Швидк.,км/год", "Дистанц.,км", "Час (год:хв:с)");
        System.out.println("---------------------------------------------------------------");

        DecimalFormat df = new DecimalFormat("#.##");
        for (Transport t : fleet) {
            double hours = t.computeTimeHours();
            String hms = formatHMS(hours);

            System.out.printf("%-12s | %10s | %10s | %15s%n",
                    t.getName(),
                    df.format(t.getSpeedKmh()),
                    df.format(t.getDistanceKm()),
                    hms
            );
        }
    }

    /** Зчитує додатне число */
    private static double readPositive(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                double val = Double.parseDouble(line.replace(',', '.'));
                if (val > 0) return val;
                System.out.println("  ⚠ Значення має бути > 0. Спробуй ще раз.");
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Некоректне число. Спробуй ще раз.");
            }
        }
    }

    /** Форматування годин у ГГ:ХХ:СС */
    private static String formatHMS(double hours) {
        long totalSeconds = Math.round(hours * 3600);
        long h = totalSeconds / 3600;
        long m = (totalSeconds % 3600) / 60;
        long s = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
}
