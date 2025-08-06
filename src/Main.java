import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LocalDate gregorianDate = getUserDate();

        System.out.println("\nYour date in:");
        System.out.println("Gregorian Calendar: " + gregorianDate);

        convertToJulian(gregorianDate);
        convertToRomulus(gregorianDate);
        convertToNuma(gregorianDate);
    }

    // Get date from user
    public static LocalDate getUserDate() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a date (YYYY-MM-DD): ");
        return LocalDate.parse(scanner.nextLine());
    }

    // Julian calendar conversion (approximate, by subtracting 13 days)
    public static void convertToJulian(LocalDate gregorianDate) {
        LocalDate julianDate = gregorianDate.minusDays(13); // Approximation valid for 20th–21st centuries
        System.out.println("Julian Calendar (approx): " + julianDate);
    }

    // Romulus calendar simulation (10 months only)
    public static void convertToRomulus(LocalDate date) {
        int dayOfYear = date.getDayOfYear();
        int romulusYear = date.getYear() + 753; // AUC (ab urbe condita)

        // Romulus calendar had 304 days. Day 305–365 are unassigned ("winter")
        if (dayOfYear > 304) {
            System.out.println("Romulus Calendar: Winter Days (No official month) in year " + romulusYear + " AUC");
            return;
        }

        String[] romulusMonths = {
                "Martius", "Aprilis", "Maius", "Junius", "Quintilis",
                "Sextilis", "September", "October", "November", "December"
        };

        int[] daysInMonths = {31, 30, 31, 30, 31, 30, 30, 31, 30, 30};
        int dayCounter = 0;

        for (int i = 0; i < romulusMonths.length; i++) {
            if (dayOfYear <= dayCounter + daysInMonths[i]) {
                int dayOfMonth = dayOfYear - dayCounter;
                System.out.println("Romulus Calendar: " + dayOfMonth + " " + romulusMonths[i] + ", Year " + romulusYear + " AUC");
                return;
            }
            dayCounter += daysInMonths[i];
        }
    }

    // Numa calendar simulation (12 lunar months, ~355 days)
    public static void convertToNuma(LocalDate date) {
        int numaYear = date.getYear() + 753; // Rough AUC (from founding of Rome)
        String[] numaMonths = {
                "Ianuarius", "Februarius", "Martius", "Aprilis", "Maius", "Junius",
                "Quintilis", "Sextilis", "September", "October", "November", "December"
        };

        // Approximate Numa month lengths (including leap month omitted)
        int[] daysInMonths = {29, 28, 31, 30, 31, 30, 31, 30, 30, 31, 30, 30};

        int dayOfYear = date.getDayOfYear();
        int dayCounter = 0;

        for (int i = 0; i < numaMonths.length; i++) {
            if (dayOfYear <= dayCounter + daysInMonths[i]) {
                int dayOfMonth = dayOfYear - dayCounter;
                System.out.println("Numa Calendar: " + dayOfMonth + " " + numaMonths[i] + ", Year " + numaYear + " AUC");
                return;
            }
            dayCounter += daysInMonths[i];
        }

        // Days beyond 355 treated as Mercedonius or intercalary period
        System.out.println("Numa Calendar: Intercalary period (Mercedonius) in Year " + numaYear + " AUC");
    }
}
