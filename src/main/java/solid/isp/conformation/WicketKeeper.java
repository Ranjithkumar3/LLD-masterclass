package solid.isp.conformation;

public class WicketKeeper implements Player, Keeper {
    @Override
    public void keep() {
        System.out.println("WK keeping wickets");
    }

    @Override
    public void bat() {
        System.out.println("WK Batting");
    }
}
