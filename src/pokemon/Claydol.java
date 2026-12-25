
package pokemon;

import ru.ifmo.se.pokemon.*;
import move.StoneEdge;

public final class Claydol extends Baltoy {

    public Claydol(String name, int level) {
        super(name, level);

        setStats(60, 70, 105, 70, 120, 75);

        addMove(new StoneEdge());
    }
}
