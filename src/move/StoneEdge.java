
package move;

import ru.ifmo.se.pokemon.*;

public final class StoneEdge extends PhysicalMove {

    public StoneEdge() {
        super(Type.ROCK, 100, 0.8);
    }

    @Override
    protected double calcCriticalHit(Pokemon attacker, Pokemon target) {
        if (Math.random() < 0.125) {
            return 2.0;
        }
        return 1.0;
    }

    @Override
    public String describe() {
        return "использует Stone Edge";
    }
}
