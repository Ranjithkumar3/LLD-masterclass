import org.junit.jupiter.api.Test;
import solid.isp.conformation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ISPTest {
//    @Test
//    void testISPViolation() {
//        Player p1 = new Batsman();
//        Player p2 = new Batsman();
//        Player p3 = new Batsman();
//        Player p4 = new Batsman();
//        Player p5 = new WicketKeeper();
//        Player p6 = new Allrounder();
//        Player p7 = new Allrounder();
//        Player p8 = new Allrounder();
//        Player p9 = new Bowler();
//        Player p10 = new Bowler();
//        Player p11 = new Bowler();
//
//        List<Player> team = new ArrayList<>();
//        team.add(p1);
//        team.add(p2);
//        team.add(p3);
//        team.add(p4);
//        team.add(p5);
//        team.add(p6);
//        team.add(p7);
//        team.add(p8);
//        team.add(p9);
//        team.add(p10);
//        team.add(p11);
//
//        for(Player p : team) {
//            //Coding towards concretion
//            if(!(p instanceof Bowler)) p.bat();
//
//            if(!(p instanceof Batsman) && !(p instanceof WicketKeeper)) p.bowl();
//
//            if(!(p instanceof WicketKeeper)) p.field();
//
//            if(!(p instanceof Batsman) && !(p instanceof Bowler) && !(p instanceof Allrounder)) p.keep();
//        }
//    }

    CricketGameHelper cricketGameHelper = new CricketGameHelper();

    @Test
    void testConformation() {
        List<Batsman> batsmen = Arrays.asList(new Batsman(), new Batsman(), new Batsman(), new Batsman());
        List<Allrounder> allrounders = Arrays.asList(new Allrounder(), new Allrounder(), new Allrounder(), new Allrounder(), new Allrounder(), new Allrounder());
        WicketKeeper wicketKeeper = new WicketKeeper();

        //Batting
        for(Batsman batsman : batsmen) {
            cricketGameHelper.bat(batsman);
        }
        for(Allrounder allrounder : allrounders) {
            cricketGameHelper.bat(allrounder);
        }

        //Keeping
        cricketGameHelper.keep(wicketKeeper);

        //Bowling
        for(Allrounder allrounder : allrounders) {
            cricketGameHelper.bowl(allrounder);
        }

        //Fielding
        for(Batsman batsman : batsmen) {
            cricketGameHelper.field(batsman);
        }
        for(Allrounder allrounder : allrounders) {
            cricketGameHelper.field(allrounder);
        }
    }
}
