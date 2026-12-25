
package pokemon;

import ru.ifmo.se.pokemon.*;
import move.ThunderShock;
import move.Thunderbolt;

public class Pichu extends Pokemon {

    public Pichu(String name, int level) {
        super(name, level);

        setType(Type.ELECTRIC);
        setStats(20, 40, 15, 35, 35, 60);

        addMove(new Thunderbolt());
        addMove(new ThunderShock());
    }
}
