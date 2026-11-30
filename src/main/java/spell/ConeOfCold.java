package main.java.spell;

import main.java.Variables;

import static main.java.Variables.Variable.IMPROVED_CONE_OF_COLD;
import static main.java.Variables.Variable.WINTERS_CHILL;
import static main.java.Variables.getVariable;

public class ConeOfCold extends Spell {
    @Override
    int getBaseDirectDamage() {
        int damage = 210;
        return damage;
    }

    @Override
    int getDirectCoefficient() {
        int coefficient = 1357;
        coefficient += 350 * (getVariable(WINTERS_CHILL) - 1);
        return coefficient;
    }

    @Override
    public int calculateDamage(int critChance, int timeSinceLastCast, int firePowerEffects) {
        int damage = super.calculateDamage(critChance, timeSinceLastCast, firePowerEffects);
        damage *= getVariable(IMPROVED_CONE_OF_COLD);
        damage /= 1000;
        damage *= getVariable(WINTERS_CHILL);
        return damage;
    }

    @Override
    int getBaseCost() {
        return 380;
    }

    @Override
    boolean isFrost() {
        return true;
    }

    @Override
    public boolean spendsWintersChill() {
        return true;
    }

    @Override
    public boolean shouldCast(boolean frozen, int scorchTime, int heatingUp, int wintersChill) {
        return wintersChill >= 5;
    }

    @Override
    public String toString() {
        return "Cone of Cold";
    }
}
