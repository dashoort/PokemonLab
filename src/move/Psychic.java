
package move;

import ru.ifmo.se.pokemon.*;

public final class Psychic extends SpecialMove {

    public Psychic() {
        super(Type.PSYCHIC, 90, 1.0);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.1) {
            Effect e = new Effect().stat(Stat.SPECIAL_DEFENSE, -1);
            p.addEffect(e);
        }
    }

    @Override
    public String describe() {
        return "использует Psychic";
    }
}
