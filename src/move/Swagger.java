
package move;

import ru.ifmo.se.pokemon.*;

public final class Swagger extends StatusMove {

    public Swagger() {
        super(Type.NORMAL, 0, 0.85);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        Effect e = new Effect().stat(Stat.ATTACK, 2);
        p.addEffect(e);
        Effect.confuse(p);
    }

    @Override
    public String describe() {
        return "использует Swagger";
    }
}
