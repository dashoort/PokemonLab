
package move;

import ru.ifmo.se.pokemon.*;

public final class QuickAttack extends PhysicalMove {

    public QuickAttack() {
        super(Type.NORMAL, 40, 1.0, 1, 1);
    }

    @Override
    public String describe() {
        return "использует Quick Attack";
    }
}
