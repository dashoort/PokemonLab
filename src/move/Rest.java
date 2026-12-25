
package move;

import ru.ifmo.se.pokemon.*;

public final class Rest extends StatusMove {

    public Rest() {
        super(Type.PSYCHIC, 0, 1.0);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        int heal = (int) Math.ceil(p.getStat(Stat.HP) - p.getHP());
        p.setMod(Stat.HP, -heal);
        Effect.sleep(p);
    }

    @Override
    public String describe() {
        return "использует Rest";
    }
}
