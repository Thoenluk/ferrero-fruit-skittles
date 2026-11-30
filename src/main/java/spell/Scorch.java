package main.java.spell;

public class Scorch extends Spell {
    @Override
    int getBaseCost() {
        return 100;
    }

    @Override
    public boolean isFire() {
        return true;
    }

    @Override
    int getBaseDirectDamage() {
        return 98;
    }

    @Override
    int getDirectCoefficient() {
        return 428;
    }

    @Override
    public boolean shouldCast(boolean frozen, int scorchTime, int heatingUp, int wintersChill) {
        return scorchTime <= 42;
    }

    @Override
    public String toString() {
        return "Scorch";
    }
}
