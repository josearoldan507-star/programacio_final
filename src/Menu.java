import java.util.Scanner;

public class Menu {

    private Scanner scanner = new Scanner(System.in);
    private PlayerManager manager = new PlayerManager();
    private MatchSimulator simulator = new MatchSimulator();

    public void start() {

        int option;

        do {
            System.out.println("\n=== ARCADE LEAGUE ===");
            System.out.println("1. Register Player");
            System.out.println("2. Simulate Match");
            System.out.println("3. Show Ranking");
            System.out.println("4. Search Player");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1:
                    registerPlayer();
                    break;

                case 2:
                    simulateMatch();
                    break;

                case 3:
                    manager.showRanking();
                    break;

                case 4:
                    searchPlayer();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (option != 5);
    }

    private void registerPlayer() {
        System.out.print("Nickname: ");
        String nickname = scanner.nextLine();

        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Level (1-100): ");
        int level = scanner.nextInt();

        manager.registerPlayer(nickname, id, level);
    }

    private void simulateMatch() {
        System.out.print("Player 1 Nickname: ");
        String nick1 = scanner.nextLine();

        System.out.print("Player 2 Nickname: ");
        String nick2 = scanner.nextLine();

        Player p1 = manager.findPlayer(nick1);
        Player p2 = manager.findPlayer(nick2);

        if (p1 == null || p2 == null) {
            System.out.println("One or both players not found.");
            return;
        }

        simulator.simulateMatch(p1, p2);
    }

    private void searchPlayer() {
        System.out.print("Enter nickname: ");
        String nickname = scanner.nextLine();

        Player player = manager.findPlayer(nickname);

        if (player == null) {
            System.out.println("Player not found.");
        } else {
            System.out.println(player);
        }
    }
}