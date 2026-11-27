package main.java.spell;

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
    public boolean shouldCast(boolean frozen, int scorchTime, int heatingUp) {
        return frozen;
    }

    @Override
    public String toString() {
        return "Ice Lance";
    }
}
