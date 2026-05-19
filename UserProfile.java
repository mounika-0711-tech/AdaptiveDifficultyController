public class UserProfile {

    private String name;
    private Difficulty difficulty;

    public UserProfile(String name) {
        this.name = name;
        this.difficulty = Difficulty.BEGINNER;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }
}