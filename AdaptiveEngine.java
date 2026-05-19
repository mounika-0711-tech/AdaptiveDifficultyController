import java.util.*;

public class AdaptiveEngine {

    private List<Integer> scores = new ArrayList<>();
    private UserProfile user = new UserProfile("User");
    private Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.print("Enter score (-1 to stop): ");
            int score = sc.nextInt();

            if (score == -1) break;

            scores.add(score);

            double avg = weightedAvg();
            String trend = predictTrend(score, avg);

            updateDifficulty(avg, trend);

            System.out.println("Avg: " + avg);
            System.out.println("Trend: " + trend);
            System.out.println("Difficulty: " + user.getDifficulty());
        }
    }

    private double weightedAvg() {

        double sum = 0, w = 1, total = 0;

        for (int i = scores.size() - 1; i >= 0; i--) {
            sum += scores.get(i) * w;
            total += w;
            w++;
        }

        return sum / total;
    }

    private String predictTrend(int last, double avg) {

        if (last > avg + 5) return "IMPROVING";
        if (last < avg - 5) return "DECLINING";
        return "STABLE";
    }

    private void updateDifficulty(double avg, String trend) {

        Difficulty d = user.getDifficulty();

        double adj = avg;

        if (trend.equals("IMPROVING")) adj += 5;
        if (trend.equals("DECLINING")) adj -= 5;

        Difficulty next = d;

        switch (d) {

            case BEGINNER:
                if (adj > 60) next = Difficulty.EASY;
                break;

            case EASY:
                if (adj > 75) next = Difficulty.MEDIUM;
                else if (adj < 40) next = Difficulty.BEGINNER;
                break;

            case MEDIUM:
                if (adj > 85) next = Difficulty.HARD;
                else if (adj < 55) next = Difficulty.EASY;
                break;

            case HARD:
                if (adj > 92) next = Difficulty.EXPERT;
                else if (adj < 70) next = Difficulty.MEDIUM;
                break;

            case EXPERT:
                if (adj < 80) next = Difficulty.HARD;
                break;
        }

        user.setDifficulty(next);
    }
}