
package pokemon;

import ru.ifmo.se.pokemon.*;
import move.RockSlide;
import move.Rest;
import move.DreamEater;
import move.DarkPulse;

public final class Yveltal extends Pokemon {

    public Yveltal(String name, int level) {
        super(name, level);

        setType(Type.DARK, Type.FLYING);
        setStats(126, 131, 95, 131, 98, 99);

        addMove(new RockSlide());
        addMove(new Rest());
        addMove(new DreamEater());
        addMove(new DarkPulse());
    }
}
