package main.java.spell;

import static java.lang.Math.min;
import static main.java.Variables.Variable.*;
import static main.java.Variables.getVariable;

public abstract class Spell {
    private final int baseCost;
    private final int baseCritChance;
    private final int critMultiplier;
    private final int refundOnCrit;
    private final int baseDirectDamage;
    private final int dotDamage;

    Spell() {
        baseCritChance = calculateBaseCritChance();
        baseCost = calculateBaseCost();
        critMultiplier = calculateCritMultiplier();
        refundOnCrit = (baseCost * getVariable(MASTER_OF_ELEMENTS_REFUND_PERCENTAGE)) / 1000;
        baseDirectDamage = calculateBaseDamage();
        dotDamage = calculateDotDamage();
    }

    public boolean usesCooldown() {
        return false;
    }

    public int calculateCritChance(final boolean frozen) {
        return frozen
                ? min(1000, baseCritChance + getVariable(SHATTER))
                : baseCritChance;
    }

    public int calculateCost(final int critChance) {
        return baseCost - ((refundOnCrit * critChance) / 1000);
    }

    public int calculateDamage(final int critChance, final int timeSinceLastCast, final int firePowerEffects) {
        int damage = baseDirectDamage;
        damage *= critChance;
        damage /= 1000;
        // dotDamage already includes crits and can't ignite, so apply it after crit considerations.
        if (hasDot()) {
            damage += calculateAppliedDotDamage(timeSinceLastCast);
        }
        if (isFire()) {
            final int firePowerMultiplier = 1000 + ((getVariable(FIRE_POWER) * firePowerEffects) / 1000);
            damage *= firePowerMultiplier;
            damage /= 1000;
        }
        if (isFrost()) {
            damage *= getVariable(ICE_BARRIER);
            damage /= 1000;
        }
        return damage;
    }

    public int getCastTime() {
        return 15;
    }

    public int calculateTotalHeatingUp(final int critChance) {
        if (!heatingUp()) {
            return 0;
        }
        int total = critChance;
        if (extraHeatingUp()) {
            total += 1000;
        }
        return total;
    }

    public int calculateTotalFingersOfFrost() {
        return 0;
    }

    public boolean spendsHeatingUp() {
        return false;
    }

    public boolean appliesWintersChill() {
        return false;
    }

    public boolean spendsWintersChill() {
        return false;
    }

    private int calculateAppliedDotDamage(final int timeSinceLastCast) {
        final int runtime = min(
                1000,
                (timeSinceLastCast * 1000) / getDotDuration()
        );
        return (dotDamage * runtime) / 1000;
    }

    private int calculateBaseCost() {
        int cost = getBaseCost();
        if (isFrost()) {
            cost *= getVariable(FROST_CHANNELING_ACTUAL_COST);
            cost /= 1000;
        }
        return cost;
    }

    private int calculateBaseCritChance() {
        int baseCritChance = getVariable(CRIT_CHANCE);
        if (isFire()) {
            baseCritChance += getVariable(CRITICAL_MASS);
        }
        return baseCritChance;
    }

    private int calculateCritMultiplier() {
        int critMultiplier = 1500;
        if (isFrost()) {
            critMultiplier *= getVariable(ICE_SHARDS);
            critMultiplier /= 1000;
        }
        if (isFire()) {
            critMultiplier *= getVariable(IGNITE);
            critMultiplier /= 1000;
        }
        return critMultiplier;
    }

    private int calculateBaseDamage() {
        final int spellPowerAddition = (calculateApplicableSpellPower() * getDirectCoefficient()) / 1000;
        int damage = getBaseDirectDamage() + spellPowerAddition;
        if (isFire()) {
            damage *= getVariable(IMPROVED_SCORCH);
            damage /= 1000;
        }
        damage *= critMultiplier;
        damage /= 1000;
        return damage;
    }

    private int calculateDotDamage() {
        final int spellPowerAddition = (calculateApplicableSpellPower() * getDotCoefficient()) / 1000;
        int damage = getBaseDotDamage() + spellPowerAddition;
        // All spells with a dot are fire. Checking would be pointless.
        // if (isFire()) {
        damage *= getVariable(IMPROVED_SCORCH);
        damage /= 1000;
        // }
        damage *= baseCritChance;
        damage /= 1000;
        return damage;
    }

    private int calculateApplicableSpellPower() {
        int spellPower = getVariable(SPELL_POWER);
        if (isFrost()) {
            spellPower += getVariable(FROST_SPELL_POWER);
        }
        if (isFire()) {
            spellPower += getVariable(FIRE_SPELL_POWER);
        }
        return spellPower;
    }

    boolean heatingUp() {
        return true;
    }

    boolean isFrost() {
        return false;
    }

    public boolean isFire() {
        return false;
    }

    int getBaseDotDamage() {
        return 0;
    }

    int getDotDuration() {
        return 0;
    }

    int getDotCoefficient() {
        return 0;
    }

    boolean hasDot() {
        return getDotDuration() > 0;
    }

    boolean extraHeatingUp() {
        return false;
    }

    abstract int getBaseDirectDamage();

    abstract int getDirectCoefficient();

    abstract int getBaseCost();

    public abstract boolean shouldCast(final boolean frozen, final int scorchTime, final int heatingUp, int wintersChill);
}
