package main.java.spell;

public class FireBlast extends Spell {
    @Override
    int getBaseCost() {
        return 220;
    }

    @Override
    public String toString() {
        return "Fire Blast";
    }

    @Override
    int getCooldown() {
        return 60;
    }

    @Override
    public boolean isFire() {
        return true;
    }

    @Override
    int getBaseDirectDamage() {
        return 247;
    }

    @Override
    int getDirectCoefficient() {
        return 428;
    }

    @Override
    boolean extraHeatingUp() {
        return true;
    }

    @Override
    public boolean shouldCast(boolean frozen, int scorchTime, int heatingUp) {
        return true;
    }
}
