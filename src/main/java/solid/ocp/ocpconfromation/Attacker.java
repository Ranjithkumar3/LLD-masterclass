package solid.ocp.ocpconfromation;

import java.util.List;

public class Attacker {
    public void attack(List<Superhero> superheroes) {
        for(Superhero s : superheroes) {
            s.attack();
        }
    }
}
