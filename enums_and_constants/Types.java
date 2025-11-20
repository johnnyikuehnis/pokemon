package indy.enums_and_constants;

/**
 * The types that are included in the game.
 */
public enum Types {
    ELECTRIC, WATER, FIRE, GHOST, GROUND, GRASS, FIGHTING, BUG, NORMAL, DARK, FLYING, PSYCHIC, NOTHING;

    /**
     * Gets the damage multiplier based on the type of the attack and what type the attack is going into
     *
     * @param atkType the attack type
     * @return the multiplier on the attack
     */
    public double getMultiplier(Types atkType){
        double mult = 1;
        switch(this){
            case ELECTRIC:
                if(atkType == GROUND) // weak to
                    mult *= 2;
                else if(atkType == ELECTRIC || atkType == FLYING) // resistant to
                    mult *= 0.5;
                break;
            case WATER:
                if(atkType == GRASS || atkType == ELECTRIC)
                    mult *= 2;
                else if(atkType == WATER || atkType == FIRE)
                    mult *= 0.5;
                break;
            case FIRE:
                if(atkType == WATER || atkType == GROUND)
                    mult *= 2;
                else if(atkType == FIRE || atkType == BUG || atkType == GRASS)
                    mult *= 0.5;
                break;
            case GHOST:
                if(atkType == GHOST || atkType == DARK)
                    mult *= 2;
                else if(atkType == BUG || atkType == PSYCHIC)
                    mult *= 0.5;
                else if(atkType == NORMAL)
                    mult *= 0;
                break;
            case GROUND:
                if(atkType == WATER || atkType == GRASS)
                    mult *= 2;
                else if(atkType == ELECTRIC)
                    mult *= 0;
                break;
            case GRASS:
                if(atkType == FIRE || atkType == BUG || atkType == FLYING)
                    mult *= 2;
                else if(atkType == GRASS || atkType == ELECTRIC || atkType == GROUND || atkType == WATER)
                    mult *= 0.5;
                break;
            case FIGHTING:
                if(atkType == DARK || atkType == BUG || atkType == FLYING)
                    mult *= 0.5;
            case BUG:
                if(atkType == FIRE || atkType == FLYING)
                    mult *= 2;
                else if(atkType == FIGHTING || atkType == GRASS || atkType == GROUND || atkType == PSYCHIC)
                    mult *= 0.5;
                break;
            case NORMAL:
                if(atkType == FIGHTING)
                    mult *= 2;
                else if(atkType == GHOST)
                    mult *= 0;
                break;
            case FLYING:
                if(atkType == ELECTRIC)
                    mult *= 2;
                else if(atkType == GRASS || atkType == BUG || atkType == FIGHTING)
                    mult *= 0.5;
                else if(atkType == GROUND)
                    mult *= 0;
                break;
            case PSYCHIC:
                if(atkType == GHOST || atkType == BUG)
                    mult *= 2;
                else if(atkType == PSYCHIC || atkType == FIGHTING)
                    mult *= 0.5;
            default:
                break;
        }
        return mult;
    }
}
