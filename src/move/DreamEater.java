
package move;

import ru.ifmo.se.pokemon.*;

public final class DreamEater extends SpecialMove {

    private double damageDealt;

    public DreamEater() {
        super(Type.PSYCHIC, 100, 1.0);
    }

    @Override
    protected boolean checkAccuracy(Pokemon attacker, Pokemon target) {
        return target.getCondition() == Status.SLEEP
                && super.checkAccuracy(attacker, target);
    }

    @Override
    protected void applyOppDamage(Pokemon p, double damage) {
        super.applyOppDamage(p, damage);
        damageDealt = damage;
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        if (damageDealt > 0) {
            int heal = (int) Math.ceil(damageDealt / 2);
            p.setMod(Stat.HP, -heal);
        }
    }

    @Override
    public String describe() {
        return "использует Dream Eater";
    }
}
