package solid.ocp.ocpviolation;

import java.util.List;

public class Attacker {
    public void attackWithSuperheroes(List<SuperHero> superheroes) {
        for(SuperHero s : superheroes) {
            switch (s) {
                case BATMAN:
                    s.attackWithBatman();
                    break;

                case SUPERMAN:
                    s.attackWithSuperman();
                    break;

                case CAPTAIN_AMERICA:
                    s.attackWithCaptainAmerica();
                    break;
            }
        }
    }
}
