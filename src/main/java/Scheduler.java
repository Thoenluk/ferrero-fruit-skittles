package main.java;

import main.java.spell.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.function.Function.identity;
import static main.java.Variables.Variable.*;
import static main.java.Variables.getVariable;

public class Scheduler {
    static {
        new Variables.Builder()
                .setImprovedConeOfCold(1000)
                .setWintersChill(1)
                .setIceBarrier(1000)
                .setCriticalMass(60)
                .setFirePower(0)
                .setIncineration(100)
                .setCritChance(60)
                .setFrostSpellPower(44)
                .setFireSpellPower(0)
                .setSpellPower(157)
                .setStartingMana(3230)
                .setManaRegen(58)
                .setFightDuration(1800);
    }

    private static final Spell SCORCH = new Scorch();
    private static final Spell CONE_OF_COLD = new ConeOfCold();
    private static final Spell ICE_LANCE = new IceLance();
    private static final Spell FIRE_BLAST = new FireBlast();
    private static final Spell FROSTFIRE_BOLT = new FrostfireBolt();
    private static final Spell PYROBLAST = new Pyroblast();
    private static final List<Spell> ALL_SPELLS = List.of(SCORCH, CONE_OF_COLD, ICE_LANCE, PYROBLAST, FIRE_BLAST, FROSTFIRE_BOLT);
    private static final List<Spell> ROTATION = List.of(SCORCH, ICE_LANCE, FROSTFIRE_BOLT);
    private static final Map<Spell, Integer> LAST_CAST = ALL_SPELLS.stream().collect(Collectors.toMap(identity(), _ -> -10_000));
    private static final Map<Spell, Integer> CAST_AMOUNTS = ALL_SPELLS.stream().collect(Collectors.toMap(identity(), _ -> 0));
    private static final Map<Spell, Integer> DAMAGE_PER_SPELL = ALL_SPELLS.stream().collect(Collectors.toMap(identity(), _ -> 0));

    int currentTime = 0;
    int totalDamage = 0;
    int mana = 0;
    int fingersOfFrost = 0;
    int heatingUp = 0;
    int wintersChill = 0;
    int ignites = 0;
    int igniteUntil = -10_000;
    int sharedCooldownUntil = -10_000;

    void main() {
        final long startTime = System.nanoTime();
        mana = getVariable(STARTING_MANA) + 600; // Mana ruby
        while (currentTime < getVariable(FIGHT_DURATION)) {
            final Spell spell = findNextSpell();
            final int timeSinceLastCast = calculateTimeSinceLastCast(spell);
            final int critChance = spell.calculateCritChance(hasFingersOfFrost());
            final int spellDamage = spell.calculateDamage(critChance, timeSinceLastCast, calculateFirePowerEffects());
            totalDamage += spellDamage;
            updateIgnite(spell, critChance);
            updateFingersOfFrost(spell);
            updateWintersChill(spell);
            updateHeatingUp(spell, critChance);
            updateMana(spell, critChance);
            LAST_CAST.put(spell, currentTime);
            if (spell.usesCooldown()) {
                sharedCooldownUntil = currentTime + 60;
            }
            currentTime += spell.getCastTime();
            CAST_AMOUNTS.compute(spell, ((_, castAmount) -> castAmount + 1));
            DAMAGE_PER_SPELL.compute(spell, ((_, damage) -> damage + spellDamage));
        }
        final long endTime = System.nanoTime();
        System.out.printf("Dealt a total of %d damage for %d dps with %d mana to spare!%n", totalDamage, totalDamage / (getVariable(FIGHT_DURATION) / 10), mana);
        System.out.printf("In so doing, cast: %s%n", CAST_AMOUNTS);
        System.out.printf("Damage per spell: %s%n", DAMAGE_PER_SPELL);
        System.out.printf("And did this all in %dus, btw :3", (endTime - startTime) / 1000);
    }

    private void updateMana(Spell spell, int critChance) {
//        System.out.printf("Spent %d mana on a %s with crit chance %d at tick %d!%n", spell.calculateCost(critChance), spell, critChance, currentTime);
        mana -= spell.calculateCost(critChance);
        mana += (getVariable(MANA_REGEN) * spell.getCastTime()) / 10;
        if (mana <= 0) {
            throw new IllegalStateException(String.format("Ran out of mana at %d :<", currentTime));
        }
    }

    private void updateFingersOfFrost(final Spell spell) {
        if (hasFingersOfFrost()) {
            fingersOfFrost -= 1000;
        }
        fingersOfFrost += spell.calculateTotalFingersOfFrost();
    }

    private void updateWintersChill(final Spell spell) {
        if (spell.appliesWintersChill()) {
            wintersChill++;
        }
        if (spell.spendsWintersChill()) {
            wintersChill = 0;
        }
    }

    private void updateIgnite(final Spell spell, final int critChance) {
        if (spell.isFire()) {
            ignites = critChance;
            igniteUntil = currentTime + 40;
        }
    }

    private void updateHeatingUp(final Spell spell, final int critChance) {
        if (spell.spendsHeatingUp()) {
            heatingUp -= 3000;
        }
        heatingUp += spell.calculateTotalHeatingUp(critChance);
    }

    private Spell findNextSpell() {
        final int scorchTime = 300 - calculateTimeSinceLastCast(SCORCH);
        for (final Spell spell : ROTATION) {
            if (isSpellReady(spell) && spell.shouldCast(hasFingersOfFrost(), scorchTime, heatingUp, wintersChill)) {
                return spell;
            }
        }
        throw new IllegalStateException("Could not find a next spell to cast?");
    }

    private boolean isSpellReady(final Spell spell) {
        if (spell.usesCooldown()) {
            return sharedCooldownUntil <= currentTime;
        }
        return true;
    }

    private boolean hasFingersOfFrost() {
        return fingersOfFrost >= 1000;
    }

    private int calculateFirePowerEffects() {
        int firePowerEffects = 1000;
        if (pyroblastDotActive()) {
            firePowerEffects += 1000;
        }
        if (igniteUntil <= currentTime) {
            firePowerEffects += ignites;
        }
        return firePowerEffects;
    }

    private boolean pyroblastDotActive() {
        return calculateTimeSinceLastCast(PYROBLAST) <= 120;
    }

    private int calculateTimeSinceLastCast(final Spell spell) {
        return currentTime - LAST_CAST.get(spell);
    }
}
