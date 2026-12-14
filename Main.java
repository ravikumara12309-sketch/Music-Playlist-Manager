
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> songs = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n=== Music Playlist Manager ===");
            System.out.println("1. Add Song");
            System.out.println("2. Remove Song");
            System.out.println("3. Display Songs");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter song name: ");
                    String song = sc.nextLine();
                    songs.add(song);
                    System.out.println("Song added successfully!");
                    break;

                case 2:
                    System.out.print("Enter song name to remove: ");
                    String removeSong = sc.nextLine();

                    if (songs.remove(removeSong)) {
                        System.out.println("Song removed successfully!");
                    } else {
                        System.out.println("Song not found!");
                    }
                    break;

                case 3:
                    System.out.println("Your Playlist:");
                    for (String s : songs) {
                        System.out.println(s);
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
