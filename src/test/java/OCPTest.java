import org.junit.jupiter.api.Test;
import solid.ocp.ocpconfromation.Batman;
import solid.ocp.ocpconfromation.Spiderman;
import solid.ocp.ocpconfromation.Superhero;
import solid.ocp.ocpconfromation.Superman;
import solid.ocp.ocpviolation.Attacker;
import solid.ocp.ocpviolation.SuperHero;

import java.util.ArrayList;
import java.util.List;

public class OCPTest {
    Attacker a = new Attacker();

    @Test
    void testOCPViolation() {
        List<SuperHero> superheroes = new ArrayList<>();
        superheroes.add(SuperHero.BATMAN);
        superheroes.add(SuperHero.CAPTAIN_AMERICA);
        superheroes.add(SuperHero.SUPERMAN);

        a.attackWithSuperheroes(superheroes);
    }

    @Test
    void testOCPConformation() {
        List<Superhero> superheroes = new ArrayList<>();
        superheroes.add(new Batman());
        superheroes.add(new Spiderman());
        superheroes.add(new Superman());

        for(Superhero s : superheroes) {
            s.attack();
        }
    }
}
