public class Player {

    private String nickname;
    private String id;
    private int level;
    private int points;

    public Player(String nickname, String id, int level) {
        this.nickname = nickname;
        this.id = id;
        this.level = level;
        this.points = 0;
    }

    public String getNickname() {
        return nickname;
    }

    public String getId() {
        return id;
    }

    public int getLevel() {
        return level;
    }

    public int getPoints() {
        return points;
    }

    public void addPoints(int points) {
        this.points += points;
    }

    @Override
    public String toString() {
        return "Nick: " + nickname + " | Level: " + level + " | Points: " + points;
    }
}
