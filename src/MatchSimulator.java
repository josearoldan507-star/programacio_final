import java.util.Random;

public class MatchSimulator {

    private Random random = new Random();

    public void simulateMatch(Player p1, Player p2) {

        if (p1 == null || p2 == null) {
            System.out.println("Invalid players.");
            return;
        }

        if (p1 == p2) {
            System.out.println("Cannot play against the same player.");
            return;
        }

        int result = random.nextInt(3); // 0,1,2

        System.out.println("\nMatch: " + p1.getNickname() + " vs " + p2.getNickname());

        switch (result) {
            case 0:
                System.out.println("Winner: " + p1.getNickname());
                p1.addPoints(3);
                break;

            case 1:
                System.out.println("Winner: " + p2.getNickname());
                p2.addPoints(3);
                break;

            case 2:
                System.out.println("Draw!");
                p1.addPoints(1);
                p2.addPoints(1);
                break;
        }
    }
}