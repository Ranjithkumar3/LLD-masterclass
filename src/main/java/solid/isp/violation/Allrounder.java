package solid.isp.violation;

public class Allrounder implements Player {
    @Override
    public void bat() {
        System.out.println("Allrounder - Batting");
    }

    @Override
    public void bowl() {
        System.out.println("Allrounder - Bowling");
    }

    @Override
    public void field() {
        System.out.println("Allrounder - Fielding");
    }

    @Override
    public void keep() {
        throw new RuntimeException("All rounder can't keep");
    }
}
