package main.java;

import java.util.EnumMap;
import java.util.Map;

import static main.java.Variables.Variable.*;

public class Variables {
    // All percentages expressed as per thousand. Accurate enough.
    private static final EnumMap<Variable, Integer> VARIABLES = new EnumMap<>(
            Map.ofEntries(
                    Map.entry(ICE_SHARDS, 2000),
                    Map.entry(FROST_CHANNELING_ACTUAL_COST, 850),
                    Map.entry(FINGERS_OF_FROST, 2),
                    Map.entry(SHATTER, 500),
                    Map.entry(IMPROVED_CONE_OF_COLD, 1000),
                    Map.entry(WINTERS_CHILL, 1),
                    Map.entry(ICE_BARRIER, 1000),
                    Map.entry(INCINERATION, 20),
                    Map.entry(IGNITE, 1400),
                    Map.entry(MASTER_OF_ELEMENTS_REFUND_PERCENTAGE, 200),
                    Map.entry(IMPROVED_SCORCH, 1150),
                    Map.entry(CRITICAL_MASS, 60),
                    Map.entry(FIRE_POWER, 30)
            )
    );

    public static int getVariable(final Variable variable) {
        return VARIABLES.get(variable);
    }

    public enum Variable {
        // 2000
        ICE_SHARDS,
        // 0850
        FROST_CHANNELING_ACTUAL_COST,
        // 2
        FINGERS_OF_FROST,
        // 0500
        SHATTER,
        // 1350
        IMPROVED_CONE_OF_COLD,
        // 2
        WINTERS_CHILL,
        // 1200
        ICE_BARRIER,
        // 100
        INCINERATION,
        // 1400
        IGNITE,
        // 0200
        MASTER_OF_ELEMENTS_REFUND_PERCENTAGE,
        // 1150
        IMPROVED_SCORCH,
        // 0060
        CRITICAL_MASS,
        // 0030
        FIRE_POWER,
        // 1060 (for 6%)
        CRIT_CHANCE,
        // 100
        FROST_SPELL_POWER,
        // 100
        FIRE_SPELL_POWER,
        // 500
        SPELL_POWER,
        // 6000
        STARTING_MANA,
        // 20
        MANA_REGEN,
        // 1800
        FIGHT_DURATION
    }

    public record Builder() {
        Builder setImprovedConeOfCold(final int improvedConeOfCold) {
            VARIABLES.put(IMPROVED_CONE_OF_COLD, improvedConeOfCold);
            return this;
        }

        Builder setWintersChill(final int wintersChill) {
            VARIABLES.put(WINTERS_CHILL, wintersChill);
            return this;
        }

        Builder setIceBarrier(final int iceBarrier) {
            VARIABLES.put(ICE_BARRIER, iceBarrier);
            return this;
        }

        Builder setIncineration(final int incineration) {
            VARIABLES.put(INCINERATION, incineration);
            return this;
        }

        Builder setImprovedScorch(final int improvedScorch) {
            VARIABLES.put(IMPROVED_SCORCH, improvedScorch);
            return this;
        }

        Builder setCriticalMass(final int criticalMass) {
            VARIABLES.put(CRITICAL_MASS, criticalMass);
            return this;
        }

        Builder setFirePower(final int firePower) {
            VARIABLES.put(FIRE_POWER, firePower);
            return this;
        }

        Builder setCritChance(final int critChance) {
            VARIABLES.put(CRIT_CHANCE, critChance);
            return this;
        }

        Builder setFrostSpellPower(final int frostSpellPower) {
            VARIABLES.put(FROST_SPELL_POWER, frostSpellPower);
            return this;
        }

        Builder setFireSpellPower(final int fireSpellPower) {
            VARIABLES.put(FIRE_SPELL_POWER, fireSpellPower);
            return this;
        }

        Builder setSpellPower(final int spellPower) {
            VARIABLES.put(SPELL_POWER, spellPower);
            return this;
        }

        Builder setStartingMana(final int startingMana) {
            VARIABLES.put(STARTING_MANA, startingMana);
            return this;
        }

        Builder setManaRegen(final int manaRegen) {
            VARIABLES.put(MANA_REGEN, manaRegen);
            return this;
        }

        Builder setFightDuration(final int fightDuration) {
            VARIABLES.put(FIGHT_DURATION, fightDuration);
            return this;
        }
    }

    private Variables() {}
}
