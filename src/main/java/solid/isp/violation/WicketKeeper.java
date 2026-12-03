package solid.isp.violation;

public class WicketKeeper implements Player {
    @Override
    public void bat() {
        System.out.println("WK Batting");
    }

    @Override
    public void bowl() {
        throw new RuntimeException("WK can't bowl");
    }

    @Override
    public void field() {
        throw new RuntimeException("WK can't field");
    }

    @Override
    public void keep() {
        System.out.println("WK keeping wickets");
    }
}
