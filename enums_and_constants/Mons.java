package indy.enums_and_constants;

import javafx.scene.image.Image;

/**
 * Enum that represents all the pokemon that are available in the game. It contains methods that return the Pokemon's
 * types (both primary and secondary, if applicable). It also gets the image for the Pokemon, its moves, and its
 * stats.
 */
public enum Mons {
    // level 0/1
    PIKACHU, MUDKIP, LITWICK, WOOPER, TANGELA, PIDGEY,

    // level 2
    MARSHTOMP, ROTOMHEAT, BRELOOM, STARAPTOR, ESPEON, RAICHU,

    // level 3
    VOLCARONA, LUDICOLO, SWAMPERT, SNORLAX, HITMONTOP, WAILORD, LEAFEON;

    /**
     * Gets the primary type of the Pokemon
     *
     * @return the primary type of the Pokemon
     */
    public Types getType1(){
        switch(this){
            case PIKACHU: case RAICHU:
                return Types.ELECTRIC;
            case MUDKIP: case SWAMPERT: case WOOPER: case MARSHTOMP: case LUDICOLO: case WAILORD:
                return Types.WATER;
            case LITWICK: case ROTOMHEAT: case VOLCARONA:
                return Types.FIRE;
            case BRELOOM: case TANGELA: case LEAFEON:
                return Types.GRASS;
            case SNORLAX: case PIDGEY: case STARAPTOR:
                return Types.NORMAL;
            case ESPEON:
                return Types.PSYCHIC;
            case HITMONTOP:
                return Types.FIGHTING;
            default:
                return Types.NOTHING;
        }
    }

    /**
     * Gets the secondary type of the Pokemon
     *
     * @return the secondary type of the Pokemon
     */
    public Types getType2(){
        switch(this){
            case MARSHTOMP: case SWAMPERT: case WOOPER:
                return Types.GROUND;
            case LUDICOLO:
                return Types.GRASS;
            case LITWICK:
                return Types.GHOST;
            case ROTOMHEAT:
                return Types.ELECTRIC;
            case VOLCARONA:
                return Types.BUG;
            case BRELOOM:
                return Types.FIGHTING;
            case STARAPTOR: case PIDGEY: case WAILORD:
                return Types.FLYING;
            default:
                return Types.NOTHING;
        }
    }


    /**
     * Gets the image for the pokemon
     *
     * @param isPlayers true if the pokemon image the method is getting is for the player's side; otherwise false
     *
     * @return the image of th pokemon
     */
    public Image getImage(boolean isPlayers){
        switch(this){
            case PIKACHU:
                if(isPlayers)
                    return Constants.PIKACHU_BACK;
                else
                    return Constants.PIKACHU_FRONT;
            case MUDKIP:
                if(isPlayers)
                    return Constants.MUDKIP_BACK;
                else
                    return Constants.MUDKIUP_FRONT;
            case LITWICK:
                if(isPlayers)
                    return Constants.LITWICK_BACK;
                else
                    return Constants.LITWICK_FRONT;
            case WOOPER:
                if(isPlayers)
                    return Constants.WOOPER_BACK;
                else
                    return Constants.WOOPER_FRONT;
            case MARSHTOMP:
                if(isPlayers)
                    return Constants.MARSHTOMP_BACK;
                else
                    return Constants.MARSHTOMP_FRONT;
            case ROTOMHEAT:
                if(isPlayers)
                    return Constants.ROTOMHEAT_BACK;
                else
                    return Constants.ROTOMHEAT_FRONT;
            case BRELOOM:
                if(isPlayers)
                    return Constants.BRELOOM_BACK;
                else
                    return Constants.BRELOOM_FRONT;
            case VOLCARONA:
                if(isPlayers)
                    return Constants.VOLCARONA_BACK;
                else
                    return Constants.VOLCARONA_FRONT;
            case LUDICOLO:
                if(isPlayers)
                    return Constants.LUDICOLO_BACK;
                else
                    return Constants.LUDICOLO_FRONT;
            case SWAMPERT:
                if(isPlayers)
                    return Constants.SWAMPERT_BACK;
                else
                    return Constants.SWAMPERT_FRONT;
            case TANGELA:
                if(isPlayers)
                    return Constants.TANGELA_BACK;
                else
                    return Constants.TANGELA_FRONT;
            case PIDGEY:
                if(isPlayers)
                    return Constants.PIDGEY_BACK;
                else
                    return Constants.PIDGEY_FRONT;
            case STARAPTOR:
                if(isPlayers)
                    return Constants.STARAPTOR_BACK;
                else
                    return Constants.STARAPTOR_FRONT;
            case ESPEON:
                if(isPlayers)
                    return Constants.ESPEON_BACK;
                else
                    return Constants.ESPEON_FRONT;
            case RAICHU:
                if(isPlayers)
                    return Constants.RAICHU_BACK;
                else
                    return Constants.RAICHU_FRONT;
            case SNORLAX:
                if(isPlayers)
                    return Constants.SNORLAX_BACK;
                else
                    return Constants.SNORLAX_FRONT;
            case HITMONTOP:
                if(isPlayers)
                    return Constants.HITMONTOP_BACK;
                else
                    return Constants.HITMONTOP_FRONT;
            case WAILORD:
                if(isPlayers)
                    return Constants.WAILORD_BACK;
                else
                    return Constants.WAILORD_FRONT;
            case LEAFEON:
                if(isPlayers)
                    return Constants.LEAFEON_BACK;
                else
                    return Constants.LEAFEON_FRONT;
            default:
                return null;
        }
    }


    /**
     * Method that gets the moves of the pokemon
     *
     * @return an array that stores the moves of the pokemon
     */
    public Moves[] getMoves(){
        switch(this){
            case PIKACHU:
                return ConstantsMoves.PIKACHU_MOVES;
            case MUDKIP:
                return ConstantsMoves.MUDKIP_MOVES;
            case LITWICK:
                return ConstantsMoves.LITWICK_MOVES;
            case WOOPER:
                return ConstantsMoves.WOOPER_MOVES;
            case MARSHTOMP:
                return ConstantsMoves.MARSHTOMP_MOVES;
            case ROTOMHEAT:
                return ConstantsMoves.ROTOMHEAT_MOVES;
            case BRELOOM:
                return ConstantsMoves.BRELOOM_MOVES;
            case VOLCARONA:
                return ConstantsMoves.VOLCARONA_MOVES;
            case LUDICOLO:
                return ConstantsMoves.LUDICOLO_MOVES;
            case SWAMPERT:
                return ConstantsMoves.SWAMPERT_MOVES;
            case TANGELA:
                return ConstantsMoves.TANGELA_MOVES;
            case PIDGEY:
                return ConstantsMoves.PIDGEY_MOVES;
            case STARAPTOR:
                return ConstantsMoves.STARAPTOR_MOVES;
            case ESPEON:
                return ConstantsMoves.ESPEON_MOVES;
            case RAICHU:
                return ConstantsMoves.RAICHU_MOVES;
            case SNORLAX:
                return ConstantsMoves.SNORLAX_MOVES;
            case HITMONTOP:
                return ConstantsMoves.HITMONTOP_MOVES;
            case WAILORD:
                return ConstantsMoves.WAILORD_MOVES;
            case LEAFEON:
                return ConstantsMoves.LEAFEON_MOVES;
            default:
                return null;
        }
    }



    /**
     * Gets the stats of the pokemon
     *
     * @return an array that stores the stats of the pokemon
     */
    public double[] getStats(){
        switch(this){
            case PIKACHU:
                return ConstantsStats.PIKACHU_STATS;
            case MUDKIP:
                return ConstantsStats.MUDKIP_STATS;
            case LITWICK:
                return ConstantsStats.LITWICK_STATS;
            case WOOPER:
                return ConstantsStats.WOOPER_STATS;
            case MARSHTOMP:
                return ConstantsStats.MARSHTOMP_STATS;
            case ROTOMHEAT:
                return ConstantsStats.ROTOMHEAT_STATS;
            case BRELOOM:
                return ConstantsStats.BRELOOM_STATS;
            case VOLCARONA:
                return ConstantsStats.VOLCARONA_STATS;
            case LUDICOLO:
                return ConstantsStats.LUDICOLO_STATS;
            case SWAMPERT:
                return ConstantsStats.SWAMPERT_STATS;
            case TANGELA:
                return ConstantsStats.TANGELA_STATS;
            case PIDGEY:
                return ConstantsStats.PIDGEY_STATS;
            case STARAPTOR:
                return ConstantsStats.STARAPTOR_STATS;
            case ESPEON:
                return ConstantsStats.ESPEON_STATS;
            case RAICHU:
                return ConstantsStats.RAICHU_STATS;
            case SNORLAX:
                return ConstantsStats.SNORLAX_STATS;
            case HITMONTOP:
                return ConstantsStats.HITMONTOP_STATS;
            case WAILORD:
                return ConstantsStats.WAILORD_STATS;
            case LEAFEON:
                return ConstantsStats.LEAFEON_STATS;
            default:
                return null;
        }
    }
}
