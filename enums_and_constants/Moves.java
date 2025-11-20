package indy.enums_and_constants;

import indy.Pokemon;
import javafx.scene.paint.Color;

/**
 * Enum that stores all the moves that are available in the game. It also does the damage calculations and
 * special effects for the move in the form of methods.
 */
public enum Moves {
    // status moves
    THUNDER_WAVE, GROWL, WILL_O_WISP, SAND_ATTACK, AGILITY,
    // weak moves
    TACKLE, THUNDER_SHOCK, BITE, LICK, EMBER, WATER_GUN, MUD_SLAP, VINE_WHIP, GUST,
    // mid moves - strong moves
    FLAMETHROWER, THUNDERBOLT, EARTH_POWER, SCALD, STOMP, FORCE_PALM, GIGA_DRAIN, WING_ATTACK, CLOSE_COMBAT, PSYCHIC,
    SHADOW_BALL, GIGA_IMPACT, FACADE, BODY_SLAM, HYDRO_PUMP, RAPID_SPIN, TRIPLE_KICK, BOUNCE,
    OVERHEAT, BUG_BUZZ, SURF, ENERGY_BALL, EARTHQUAKE;

    private int PP;

    /**
     * Calculation for the damage that a move will do to the opposing pokemon. It's done by multiplying
     * a constant by the base damage of the move by the user attack/opp defense by the type multiplier by the
     * same type attack bonus (STAB if the move type is the same as the user's type), then dividing that by 50,
     * then adding 2.
     *
     * @param user the user of the move
     * @param opp the target for the move
     * @param moveDamage the base damage of the move
     * @param typeMult the multiplier that comes from type advantage or disadvantage
     *
     * @return the damage that the move will end up doing
     */
    private double damageCalc(Pokemon user, Pokemon opp, double moveDamage, double typeMult){
        double numerator = 10 * moveDamage * (user.getStats()[1]/opp.getStats()[2]) * typeMult; // 10 is a constant
        if(user.getType1() == this.getType() || user.getType2() == this.getType())
            numerator *= 1.5; // STAB bonus
        if(typeMult == 0 || moveDamage == 0)
            return 0;
        return numerator / 50 + 2;
    }

    /**
     * Gets the maximum PP (power points) that can be used for each move.
     *
     * @return the maximum PP of the move
     */
    public int getPPStart(){
        switch(this){
            case TACKLE:
            case FACADE:
            case LICK:
            case MUD_SLAP:
                return 20;
            case THUNDER_SHOCK:
            case GUST:
            case VINE_WHIP:
            case WATER_GUN:
            case EMBER:
            case BITE:
            case WING_ATTACK:
            case STOMP:
            case TRIPLE_KICK:
            case RAPID_SPIN:
                return 15;
            case FLAMETHROWER:
            case SHADOW_BALL:
            case PSYCHIC:
            case ENERGY_BALL:
            case SURF:
            case BUG_BUZZ:
            case EARTH_POWER:
            case THUNDERBOLT:
            case SCALD:
            case FORCE_PALM:
            case GIGA_DRAIN:
            case EARTHQUAKE:
            case BODY_SLAM:
            case BOUNCE:
                return 10;
            case OVERHEAT:
            case GIGA_IMPACT:
            case CLOSE_COMBAT:
            case HYDRO_PUMP:
                return 5;
            default:
                return 30;
        }

    }

    /**
     * Gets the type of the move
     *
     * @return the type of the move
     */
    private Types getType(){
        switch(this){
            case THUNDERBOLT: case THUNDER_SHOCK:
                return Types.ELECTRIC;
            case STOMP: case TACKLE: case GIGA_IMPACT: case FACADE: case BODY_SLAM: case RAPID_SPIN:
                return Types.NORMAL;
            case EMBER: case OVERHEAT: case FLAMETHROWER:
                return Types.FIRE;
            case MUD_SLAP: case EARTHQUAKE: case EARTH_POWER:
                return Types.GROUND;
            case BITE:
                return Types.DARK;
            case LICK: case SHADOW_BALL:
                return Types.GHOST;
            case SURF: case SCALD: case WATER_GUN: case HYDRO_PUMP:
                return Types.WATER;
            case BUG_BUZZ:
                return Types.BUG;
            case FORCE_PALM: case CLOSE_COMBAT: case TRIPLE_KICK:
                return Types.FIGHTING;
            case GIGA_DRAIN: case ENERGY_BALL: case VINE_WHIP:
                return Types.GRASS;
            case GUST: case WING_ATTACK: case BOUNCE:
                return Types.FLYING;
            case PSYCHIC:
                return Types.PSYCHIC;
            default:
                return Types.NOTHING;
        }
    }


    /**
     * Removes the underscore from a move name to make it look better in game.
     *
     * @return a string of the move name without the underscore
     */
    public String removeUnderscore(){
        String str = "";
        String moveString = this.toString();
        for(int i = 0; i < moveString.length(); i++){
            if(!(moveString.substring(i, i+1).equals("_"))){
                str += moveString.substring(i, i+1);
            }
            else
                str += " ";
        }
        return str;
    }


    /**
     * Does the move. This includes doing the damage or special effects (lowering atk, increasing speed, burn, etc),
     * checking for accuracy, and returning a String that describes what just happened
     * (whether it missed, any special effects, etc).
     *
     * @param damageMult an array containing the base damage value and the attack multiplier
     * @param user the user of the move
     * @param opp the pokemon being attacked
     * @return a string describing what just happened
     */
    public String doMove(double[] damageMult, Pokemon user, Pokemon opp){
        int rand = (int)(Math.random() * 10);
        String returnString = "";
        int accuracyCheck = (int)(Math.random() * 100);
        if(accuracyCheck > user.getStats()[4])
            return ", but missed!";
        switch(this){
            case FACADE:
                if(user.getStatus() != null)
                    damageMult[0] *= 2;
            case THUNDER_SHOCK: case THUNDERBOLT: case BODY_SLAM:
                if(rand == 0) {
                    opp.setStatus(StatusEffect.PARALYSIS);
                    opp.setNameColor(Color.YELLOW);
                    returnString += ", " + opp.getMonName().toString() + " was paralyzed";
                }
                break;
            case LICK:
                if(rand < 3) {
                    opp.setStatus(StatusEffect.PARALYSIS);
                    opp.setNameColor(Color.YELLOW);
                    returnString += ", " + opp.getMonName().toString() + " was paralyzed";
                }
                break;
            case EMBER: case FLAMETHROWER:
                if(rand == 0) {
                    opp.setStatus(StatusEffect.BURN);
                    opp.setNameColor(Color.DARKRED);
                    returnString += ", " + opp.getMonName().toString() + " was burned";
                }
                break;
            case MUD_SLAP: case SAND_ATTACK:
                opp.setAccuracy(opp.getStats()[4] * 0.85);
                returnString += ", " + opp.getMonName().toString() + " had its accuracy lowered";
                break;
            case THUNDER_WAVE:
                opp.setStatus(StatusEffect.PARALYSIS);
                opp.setNameColor(Color.YELLOW);
                returnString += ", " + opp.getMonName().toString() + " was paralyzed";
                break;
            case GROWL:
                opp.setAttack(opp.getStats()[1] * 0.85);
                returnString += ", " + opp.getMonName().toString() + " had its attack lowered";
                break;
            case WILL_O_WISP:
                if(rand < 8) {
                    opp.setStatus(StatusEffect.BURN);
                    opp.setNameColor(Color.DARKRED);
                    returnString += ", " + opp.getMonName().toString() + " was burned";
                }
                else
                    return ", but the attack missed";
                break;
            case EARTH_POWER: case BUG_BUZZ: case ENERGY_BALL: case SHADOW_BALL:
                if(rand < 2) {
                    opp.setDefense(opp.getStats()[2] * 0.85);
                    returnString += ", " + opp.getMonName().toString() + " had its defense lowered";
                }
                break;
            case SCALD:
                if(rand < 3) {
                    opp.setStatus(StatusEffect.BURN);
                    opp.setNameColor(Color.DARKRED);
                    returnString += ", " + opp.getMonName().toString() + " was burned";
                }
                break;
            case FORCE_PALM:
                if(rand < 2){
                    opp.setStatus(StatusEffect.PARALYSIS);
                    opp.setNameColor(Color.YELLOW);
                    returnString += ", " + opp.getMonName().toString() + " was paralyzed";
                }
                break;
            case GIGA_DRAIN:
                if(user.getHP() < user.getMaxHP()) {
                    if(user.getHP() + -damageMult[0] / 2 < user.getMaxHP())
                        user.updateHP(-damageMult[0] / 2);
                    else
                        user.updateHP(user.getMaxHP() - user.getHP());
                    returnString += ", " + user.getMonName().toString() + " drained some HP";
                }
                else
                    returnString += ", " + user.getMonName().toString() + " drained some HP, but it was already" +
                            "at full health";
                break;
            case OVERHEAT:
                if(rand <= 7) {
                    user.setAttack(user.getStats()[1] * 0.66);
                    returnString += ", " + user.getMonName().toString() + " had its attack lowered";
                }
                else{
                    return ", but the attack missed";
                }
                break;
            case AGILITY:
                user.setSpeed(user.getStats()[3] * 1.5);
                returnString += ", " + user.getMonName().toString() + " raised its speed";
                break;
            case CLOSE_COMBAT:
                user.setDefense(user.getStats()[2] * 0.66);
                returnString += ", " + user.getMonName().toString() + " had its defense lowered";
                break;
            case HYDRO_PUMP:
                if(rand > 7) {
                    return ", but the attack missed";
                }
                break;
            case RAPID_SPIN:
                user.setSpeed(user.getStats()[3] * 1.3);
                returnString += ", " + user.getMonName().toString() + " raised its speed";
                break;
            case TRIPLE_KICK:
                returnString += ", " + user.getMonName().toString() + " attacked three times";
                break;
            case BOUNCE:
                if(rand > 8) {
                    return ", but the attack missed";
                }
                break;
            default:
                break;
        }

        // accounts for the randomness in damage by taking up to 15% off the damage
        double lowRollHighRoll = damageMult[0] * 0.15 * Math.random();
        opp.updateHP(damageMult[0] - lowRollHighRoll);
        if(damageMult[1] == 2 || damageMult[1] == 4)
            returnString += ", and it was super effective!";
        else if(damageMult[1] == 0.5 || damageMult[1] == 0.25)
            returnString += ", and it was not very effective!";
        else if(damageMult[1] == 0)
            returnString += ", but it had no effect";
        return returnString;

    }


    /**
     * Gets the base damage of the move
     * @return the base damage of the move
     */
    private double getBaseDamage(){
        switch(this){
            case TACKLE:
            case FACADE:
                return 50;
            case THUNDER_SHOCK:
            case GUST:
            case VINE_WHIP:
            case WATER_GUN:
            case EMBER:
                return 40;
            case BITE:
            case WING_ATTACK:
                return 60;
            case LICK:
            case MUD_SLAP:
                return 30;
            case FLAMETHROWER:
            case SHADOW_BALL:
            case PSYCHIC:
            case ENERGY_BALL:
            case SURF:
            case BUG_BUZZ:
            case EARTH_POWER:
            case THUNDERBOLT:
                return 90;
            case SCALD:
                return 80;
            case STOMP:
            case TRIPLE_KICK:
            case RAPID_SPIN:
                return 65;
            case FORCE_PALM:
            case GIGA_DRAIN:
                return 75;
            case OVERHEAT:
            case GIGA_IMPACT:
                return 130;
            case EARTHQUAKE:
                return 100;
            case CLOSE_COMBAT:
            case HYDRO_PUMP:
                return 120;
            case BODY_SLAM:
            case BOUNCE:
                return 85;
            default:
                return 0;
        }
    }

    /**
     * Gets the actual damage of the move. This is found using the damage calculation.
     *
     * @param user the user of the move
     * @param opp the pokemon being attacked
     * @return an array containing the damage in the 0 index and the multiplier in the 1 index
     */
    public double[] getDamage(Pokemon user, Pokemon opp){
        double[] damageMult = new double[2];
        damageMult[1] = 1;
        damageMult[1] *= opp.getType1().getMultiplier(this.getType()) * opp.getType2().getMultiplier(this.getType());
        damageMult[0] = this.damageCalc(user, opp, -this.getBaseDamage(), damageMult[1]);

        return damageMult;
    }

}
