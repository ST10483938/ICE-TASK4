import java.util.Scanner;
import java.util.ArrayList;

public class Series {
    private static Scanner sc = new Scanner(System.in);

    public static void CaptureSeries() {
        System.out.print("Enter Student ID: ");
        int studentID = sc.nextInt();
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();
        System.out.print("Enter Age Restriction: ");
        int ageRestriction = sc.nextInt();
        System.out.print("Enter Number of Episodes: ");
        int episodes = sc.nextInt();

        SeriesData series = new SeriesData(( studentID, studentName, ageRestriction, episodes));
        System.out.println("Series captuted successfully");
    }

    public static void SearchSeries() {
        System.out.print("Enter Student ID: ");
        int studentID = sc.nextInt();
        for (SeriesData seriesData ) {
            if (seriesData.getId().equals(studentID)) {
                System.out.println(seriesData);
                return;
            }
        }

        System.out.println("Student ID not found");
    }

    public static void UpdateSeries() {
        System.out.print("Enter Student ID: ");
        int studentID = sc.nextInt();
        for (SeriesData seriesData :) ;
        if (SeriesData.getId().equals(studentID)) {
            System.out.println("Enter the new Series Name: ");
            String newSeriesName = sc.next();
            System.out.println("Enter the new Age Restriction: ");
            int newAgeRestriction = sc.nextInt();
            System.out.println("Enter the new Number of Episodes: ");
            int newEpisodes = sc.nextInt();
            System.out.println("Series updated successfully");
            return;
        }
        System.out.println("Student ID not found");
    }

    public static void DeleteSeries() {
        System.out.print("Enter Series ID to delete: ");
        int studentID = sc.nextInt();
        for (SeriesData seriesData :) {
            if (seriesData.getId().equals(studentID)) {
                seriesList.remove(seriesData);
                System.out.println("Series deleted successfully");
                return;
            }
            System.out.println("Series not found");
        }

        public static void SeriesReport() {
            System.out.print("\n--- Series Report ---");

            System.out.println();
        }

        public void ExitSeriesApplication() {
            System.out.println("Exiting application... Goodbye");
            System.exit(0);
        }
    }
}

