package indy.enums_and_constants;

/**
 * Constants class that stores the base stats of all the pokemon in the game. There are 9 values stored in the
 * arrays. In order, they go HP, Attack, Defense, Speed, Accuracy, then the 4 PP values for the moves.
 */
public class ConstantsStats {
    //HashMap<Moves[], List<Double>> map = new HashMap<Moves[], List<Double>>();


    // stats go hp, attack, def, speed, accuracy, then the PP for each of the pokemon's moves
    // all stats are pulled directly from the actual games (except PP, those are estimated)
    // attack is the higher one between atk and sp atk
    // def is the higher one between def and spdf


    public static double[] PIKACHU_STATS = {35, 55, 50, 90, 100,
            ConstantsMoves.PIKACHU_MOVES[0].getPPStart(), ConstantsMoves.PIKACHU_MOVES[1].getPPStart(),
            ConstantsMoves.PIKACHU_MOVES[2].getPPStart(), ConstantsMoves.PIKACHU_MOVES[3].getPPStart()};
    public static double[] MUDKIP_STATS = {50, 70, 50, 40, 100,
            ConstantsMoves.MUDKIP_MOVES[0].getPPStart(), ConstantsMoves.MUDKIP_MOVES[1].getPPStart(),
            ConstantsMoves.MUDKIP_MOVES[2].getPPStart(), ConstantsMoves.MUDKIP_MOVES[3].getPPStart()};
    public static double[] LITWICK_STATS = {50, 65, 55, 20, 100,
            ConstantsMoves.LITWICK_MOVES[0].getPPStart(), ConstantsMoves.LITWICK_MOVES[1].getPPStart(),
            ConstantsMoves.LITWICK_MOVES[2].getPPStart(), ConstantsMoves.LITWICK_MOVES[3].getPPStart()};
    public static double[] WOOPER_STATS = {55, 50, 45, 15, 100,
            ConstantsMoves.WOOPER_MOVES[0].getPPStart(), ConstantsMoves.WOOPER_MOVES[1].getPPStart(),
            ConstantsMoves.WOOPER_MOVES[2].getPPStart(), ConstantsMoves.WOOPER_MOVES[3].getPPStart()}; // buffed
    public static double[] MARSHTOMP_STATS = {70, 85, 70, 50, 100,
            ConstantsMoves.MARSHTOMP_MOVES[0].getPPStart(), ConstantsMoves.MARSHTOMP_MOVES[1].getPPStart(),
            ConstantsMoves.MARSHTOMP_MOVES[2].getPPStart(), ConstantsMoves.MARSHTOMP_MOVES[3].getPPStart()};
    public static double[] TANGELA_STATS = {65, 70, 85, 60, 100,
            ConstantsMoves.TANGELA_MOVES[0].getPPStart(), ConstantsMoves.TANGELA_MOVES[1].getPPStart(),
            ConstantsMoves.TANGELA_MOVES[2].getPPStart(), ConstantsMoves.TANGELA_MOVES[3].getPPStart()}; // nerfed
    public static double[] PIDGEY_STATS = {40, 45, 40, 56, 100,
            ConstantsMoves.PIDGEY_MOVES[0].getPPStart(), ConstantsMoves.PIDGEY_MOVES[1].getPPStart(),
            ConstantsMoves.PIDGEY_MOVES[2].getPPStart(), ConstantsMoves.PIDGEY_MOVES[3].getPPStart()};
    public static double[] ROTOMHEAT_STATS = {50, 105, 107, 86, 100,
            ConstantsMoves.ROTOMHEAT_MOVES[0].getPPStart(), ConstantsMoves.ROTOMHEAT_MOVES[1].getPPStart(),
            ConstantsMoves.ROTOMHEAT_MOVES[2].getPPStart(), ConstantsMoves.ROTOMHEAT_MOVES[3].getPPStart()};
    public static double[] BRELOOM_STATS = {60, 130, 80, 70, 100,
            ConstantsMoves.BRELOOM_MOVES[0].getPPStart(), ConstantsMoves.BRELOOM_MOVES[1].getPPStart(),
            ConstantsMoves.BRELOOM_MOVES[2].getPPStart(), ConstantsMoves.BRELOOM_MOVES[3].getPPStart()};
    public static double[] VOLCARONA_STATS = {85, 135, 105, 100, 100,
            ConstantsMoves.VOLCARONA_MOVES[0].getPPStart(), ConstantsMoves.VOLCARONA_MOVES[1].getPPStart(),
            ConstantsMoves.VOLCARONA_MOVES[2].getPPStart(), ConstantsMoves.VOLCARONA_MOVES[3].getPPStart()};
    public static double[] LUDICOLO_STATS = {80, 90, 100, 70, 100,
            ConstantsMoves.LUDICOLO_MOVES[0].getPPStart(), ConstantsMoves.LUDICOLO_MOVES[1].getPPStart(),
            ConstantsMoves.LUDICOLO_MOVES[2].getPPStart(), ConstantsMoves.LUDICOLO_MOVES[3].getPPStart()};
    public static double[] SWAMPERT_STATS = {100, 110, 90, 60, 100,
            ConstantsMoves.SWAMPERT_MOVES[0].getPPStart(), ConstantsMoves.SWAMPERT_MOVES[1].getPPStart(),
            ConstantsMoves.SWAMPERT_MOVES[2].getPPStart(), ConstantsMoves.SWAMPERT_MOVES[3].getPPStart()};
    public static double[] STARAPTOR_STATS = {85, 120, 70, 100, 100,
            ConstantsMoves.STARAPTOR_MOVES[0].getPPStart(), ConstantsMoves.STARAPTOR_MOVES[1].getPPStart(),
            ConstantsMoves.STARAPTOR_MOVES[2].getPPStart(), ConstantsMoves.STARAPTOR_MOVES[3].getPPStart()};
    public static double[] ESPEON_STATS = {65, 130, 95, 110, 100,
            ConstantsMoves.ESPEON_MOVES[0].getPPStart(), ConstantsMoves.ESPEON_MOVES[1].getPPStart(),
            ConstantsMoves.ESPEON_MOVES[2].getPPStart(), ConstantsMoves.ESPEON_MOVES[3].getPPStart()};
    public static double[] RAICHU_STATS = {60, 90, 80, 110, 100,
            ConstantsMoves.RAICHU_MOVES[0].getPPStart(), ConstantsMoves.RAICHU_MOVES[1].getPPStart(),
            ConstantsMoves.RAICHU_MOVES[2].getPPStart(), ConstantsMoves.RAICHU_MOVES[3].getPPStart()};
    public static double[] SNORLAX_STATS = {160, 100, 100, 30, 100,
            ConstantsMoves.SNORLAX_MOVES[0].getPPStart(), ConstantsMoves.SNORLAX_MOVES[1].getPPStart(),
            ConstantsMoves.SNORLAX_MOVES[2].getPPStart(), ConstantsMoves.SNORLAX_MOVES[3].getPPStart()}; // nerfed
    public static double[] HITMONTOP_STATS = {50, 110, 110, 90, 100,
            ConstantsMoves.HITMONTOP_MOVES[0].getPPStart(), ConstantsMoves.HITMONTOP_MOVES[1].getPPStart(),
            ConstantsMoves.HITMONTOP_MOVES[2].getPPStart(), ConstantsMoves.HITMONTOP_MOVES[3].getPPStart()}; // buffed
    public static double[] WAILORD_STATS = {170, 90, 45, 60, 100,
            ConstantsMoves.WAILORD_MOVES[0].getPPStart(), ConstantsMoves.WAILORD_MOVES[1].getPPStart(),
            ConstantsMoves.WAILORD_MOVES[2].getPPStart(), ConstantsMoves.WAILORD_MOVES[3].getPPStart()};
    public static double[] LEAFEON_STATS = {65, 110, 130, 95, 100,
            ConstantsMoves.LEAFEON_MOVES[0].getPPStart(), ConstantsMoves.LEAFEON_MOVES[1].getPPStart(),
            ConstantsMoves.LEAFEON_MOVES[2].getPPStart(), ConstantsMoves.LEAFEON_MOVES[3].getPPStart()};
}
