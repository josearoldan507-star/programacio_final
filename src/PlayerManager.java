import java.util.*;

public class PlayerManager {

    private ArrayList<Player> players = new ArrayList<>();

    public void registerPlayer(String nickname, String id, int level) {
        Player player = new Player(nickname, id, level);
        players.add(player);
        System.out.println("Player registered successfully.");
    }

    public Player findPlayer(String nickname) {
        for (Player p : players) {
            if (p.getNickname().equalsIgnoreCase(nickname)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void showRanking() {
        if (players.isEmpty()) {
            System.out.println("No players registered.");
            return;
        }

        players.sort((a, b) -> b.getPoints() - a.getPoints());

        System.out.println("\n=== TOP 5 PLAYERS ===");
        System.out.println("Nick\tLevel\tPoints");

        for (int i = 0; i < Math.min(5, players.size()); i++) {
            Player p = players.get(i);
            System.out.println(p.getNickname() + "\t" + p.getLevel() + "\t" + p.getPoints());
        }
    }
}