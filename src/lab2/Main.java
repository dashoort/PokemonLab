
package lab2;
import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle battle = new Battle();

        Pokemon p1 = new Yveltal("Ивелтал", 1);
        Pokemon p2 = new Baltoy("Балтой", 1);
        Pokemon p3 = new Claydol("Клейдол", 1);
        Pokemon p4 = new Pichu("Пичу", 1);
        Pokemon p5 = new Pikachu("Пикачу", 5);
        Pokemon p6 = new Raichu("Райчу", 5);

        battle.addAlly(p1);
        battle.addAlly(p2);
        battle.addAlly(p3);

        battle.addFoe(p4);
        battle.addFoe(p5);
        battle.addFoe(p6);

        battle.go();
    }
}
