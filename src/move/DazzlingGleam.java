
package move;

import ru.ifmo.se.pokemon.*;

public final class DazzlingGleam extends SpecialMove {

    public DazzlingGleam() {
        super(Type.FAIRY, 80, 1.0);
    }

    @Override
    public String describe() {
        return "использует Dazzling Gleam";
    }
}
