package main.java.spell;

public class FrostfireBolt extends Spell {
    @Override
    public int calculateTotalFingersOfFrost() {
        return 300;
    }

    @Override
    int getBaseCost() {
        return 205;
    }

    @Override
    public int getCastTime() {
        return 25;
    }

    @Override
    int getBaseDirectDamage() {
        return 110;
    }

    @Override
    int getDirectCoefficient() {
        return 814;
    }

    @Override
    int getBaseDotDamage() {
        return 27;
    }

    @Override
    int getDotDuration() {
        return 90;
    }

    @Override
    int getDotCoefficient() {
        return 600;
    }

    @Override
    boolean isFrost() {
        return true;
    }

    @Override
    public boolean isFire() {
        return true;
    }

    @Override
    public boolean shouldCast(boolean frozen, int scorchTime, int heatingUp, int wintersChill) {
        return true;
    }

    @Override
    public String toString() {
        return "Frostfire Bolt";
    }
}
