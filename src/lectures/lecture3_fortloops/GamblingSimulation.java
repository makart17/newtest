package lectures.lecture3_fortloops;

public class GamblingSimulation {

    public static void main(String[] args) {
        int stake = 1000;
        int goal = 1500;
        int trials = 100;

        int bets = 0;
        int wins = 0;
        for (int t = 0; t < trials; t++) {
            int cash = stake;
            while (cash > 0 && cash < goal) {
                bets++;
                if (Math.random() < 0.5) {
                    cash++;
                } else {
                    cash--;
                }
            }
            if (cash == goal) {
                wins++;
            }
        }

        System.out.println(wins + " wins of " + trials);
        System.out.println("Percent of games won = " + (100.0 * wins / trials));
        System.out.println("Average number of bets = " + 1.0 * bets / trials);
    }

}
