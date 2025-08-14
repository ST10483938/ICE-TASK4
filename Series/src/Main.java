import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("1. Capture series: ");
            System.out.println("2. Search Series: ");
            System.out.println("3. Update Series: ");
            System.out.println("4. Delete Series: ");
            System.out.println("5. Series Report: ");
            System.out.println("6. Exit: ");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    Series.CaptureSeries();
                    break;
                    case 2:
                        Series.SearchSeries();
                        break;
                        case 3:
                            Series.UpdateSeries();
                            break;
                            case 4:
                                Series.DeleteSeries();
                                break;
                                case 5:
                                    Series.SeriesReport();
                                    break;
                                    case 6:
                                        Series.ExitSeriesApplication();
                                        break;
                default:
                                    System.out.println("Invalid choice");
                                        }
            }
        }
    }
