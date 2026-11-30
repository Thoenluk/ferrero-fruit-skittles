package main.java.spell;

import main.java.Variables;

import static main.java.Variables.Variable.INCINERATION;
import static main.java.Variables.getVariable;

public class IceLance extends Spell {
    @Override
    int getBaseCost() {
        return 70;
    }

    @Override
    int getBaseDirectDamage() {
        return 192;
    }

    @Override
    public boolean usesCooldown() {
        return true;
    }

    @Override
    boolean heatingUp() {
        return false;
    }

    @Override
    boolean isFrost() {
        return true;
    }

    @Override
    int getDirectCoefficient() {
        return 1714;
    }

    @Override
    public boolean appliesWintersChill() {
        return true;
    }

    @Override
    public int calculateCritChance(boolean frozen) {
        return super.calculateCritChance(frozen) + getVariable(INCINERATION);
    }

    @Override
    public boolean shouldCast(boolean frozen, int scorchTime, int heatingUp, int wintersChill) {
        return frozen;
    }

    @Override
    public String toString() {
        return "Ice Lance";
    }
}
