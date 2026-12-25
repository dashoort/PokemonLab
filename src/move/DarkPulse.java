
package move;

import ru.ifmo.se.pokemon.*;

public final class DarkPulse extends SpecialMove {

    public DarkPulse() {
        super(Type.DARK, 80, 1.0);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.2) {
            Effect.flinch(p);
        }
    }

    @Override
    public String describe() {
        return "использует Dark Pulse";
    }
}
