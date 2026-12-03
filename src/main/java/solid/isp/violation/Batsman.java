package solid.isp.violation;

public class Batsman implements Player {
    @Override
    public void bat() {
        System.out.println("Batsman Batting");
    }

    @Override
    public void bowl() {
        throw new RuntimeException("Batsman can't bowl");
    }

    @Override
    public void field() {
        System.out.println("Batsman Fielding");
    }

    @Override
    public void keep() {
        System.out.println("Batsman can't keep wickets");
    }
}
