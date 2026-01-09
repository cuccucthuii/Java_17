package HomeWork.K01;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("===== MOVIE MENU =====");
            System.out.println("1. Display Movies");
            System.out.println("2. Add Movie");
            System.out.println("3. Update Movie");
            System.out.println("4. Delete Movie");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    displayMovies();
                    break;
                case 2:
                    createMovie(scanner);
                    break;
                case 3:
                    updateMovie(scanner);
                    break;
                case 4:
                    deleteMovie(scanner);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        } while (true);
    }

    public static void displayMovies() {
        List<Movie> list = MovieBusiness.findAllMovies();
        list.forEach(System.out::println);
    }

    public static void createMovie(Scanner scanner) {
        Movie movie = new Movie();
        movie.inputData(scanner);
        boolean result = MovieBusiness.createMovie(movie);
        System.out.println(result ? "Add success" : "Add failed");
    }

    public static void updateMovie(Scanner scanner) {
        System.out.print("Enter movie id: ");
        int id = Integer.parseInt(scanner.nextLine());
        Movie movie = MovieBusiness.findMovieById(id);

        if (movie == null) {
            System.out.println("Movie not found");
            return;
        }

        do {
            System.out.println("1. Title");
            System.out.println("2. Director");
            System.out.println("3. Year");
            System.out.println("4. Save & Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> {
                    System.out.print("New title: ");
                    movie.setTitle(scanner.nextLine());
                }
                case 2 -> {
                    System.out.print("New director: ");
                    movie.setDirector(scanner.nextLine());
                }
                case 3 -> {
                    System.out.print("New year: ");
                    movie.setYear(Integer.parseInt(scanner.nextLine()));
                }
                case 4 -> {
                    MovieBusiness.updateMovie(movie);
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        } while (true);
    }

    public static void deleteMovie(Scanner scanner) {
        System.out.print("Enter movie id: ");
        int id = Integer.parseInt(scanner.nextLine());
        boolean result = MovieBusiness.deleteMovieById(id);
        System.out.println(result ? "Delete success" : "Delete failed");
    }
}