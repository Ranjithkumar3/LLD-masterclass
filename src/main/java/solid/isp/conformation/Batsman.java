package solid.isp.conformation;


public class Batsman implements Player, Fielder {
    @Override
    public void bat() {
        System.out.println("Batsman Batting");
    }

    @Override
    public void field() {
        System.out.println("Batsman Fielding");
    }
}
