public class Main {
    public static void main(String[] args) {
        TeamFactory factory1 = new StrikerTeamFactory();
        TeamFactory factory2 = new MidTeamFactory();

        Player player1 = factory1.createPlayer();
        Coach coach1 = factory1.createCoach();

        Player player2 = factory2.createPlayer();
        Coach coach2 = factory2.createCoach();

        coach1.coach();
        player1.play();

        coach2.coach();
        player2.play();
    }
}
