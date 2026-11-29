package solid.ocp.ocpviolation;

public enum SuperHero {
    BATMAN,
    SUPERMAN,
    CAPTAIN_AMERICA;

    public void attackWithBatman() {
        System.out.println("Batman attacking...");
    }

    public void attackWithSuperman() {
        System.out.println("Superman attacking...");
    }

    public void attackWithCaptainAmerica() {
        System.out.println("Captain America attacking...");
    }
}
