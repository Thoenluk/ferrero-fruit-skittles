package main.java.spell;

public class Pyroblast extends Spell {
    @Override
    int getBaseCost() {
        return 240;
    }

    @Override
    int getBaseDirectDamage() {
        return 260;
    }

    @Override
    int getDirectCoefficient() {
        return 1000;
    }

    @Override
    int getBaseDotDamage() {
        return 100;
    }

    @Override
    int getDotDuration() {
        return 120;
    }

    @Override
    int getDotCoefficient() {
        return 700;
    }

    @Override
    boolean heatingUp() {
        return false;
    }

    @Override
    public boolean spendsHeatingUp() {
        return true;
    }

    @Override
    public boolean isFire() {
        return true;
    }

    @Override
    public boolean shouldCast(boolean frozen, int scorchTime, int heatingUp, int wintersChill) {
        return heatingUp >= 3000;
    }

    @Override
    public String toString() {
        return "Pyroblast";
    }
}
