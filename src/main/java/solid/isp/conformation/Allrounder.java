package solid.isp.conformation;

public class Allrounder implements Player, Bowler, Fielder {
    @Override
    public void bowl() {
        System.out.println("Allrounder - Bowling");
    }

    @Override
    public void field() {
        System.out.println("Allrounder - Fielding");
    }

    @Override
    public void bat() {
        System.out.println("Allrounder - Batting");
    }
}
