package solid.isp.violation;

public class Bowler implements Player {
    @Override
    public void bat() {
        throw new RuntimeException("Bowler can't bat");
    }

    @Override
    public void bowl() {
        System.out.println("Bowler Bowling");
    }

    @Override
    public void field() {
        System.out.println("Bowler Fielding");
    }

    @Override
    public void keep() {
        throw new RuntimeException("Bowler can't keep");
    }
}
