README

![Project Report Page 1](./user_guide/User%20Guide-1.png)
![Project Report Page 2](./user_guide/User%20Guide-2.png)
![Project Report Page 3](./user_guide/User%20Guide-3.png)
![Project Report Page 4](./user_guide/User%20Guide-4.png)



<!-- Overview:

    My project was to design pokemon. The gameplay loop involves two main components: overworld traversal
    and battling. In this simplified version, a player sprite moves around on screen containing patches of grass that
    are randomly generated, 3 NPCs (trainers) that you can fight, and a healing station at the top left.
    Anytime the player character is in the grass, there’s a random chance you’ll run into a Pokémon, and a battle
    will be begin. If you run into the sight of a trainer, the a battle involving a series of pokemon will begin.
    After defeating a trainer, they can't fight again until the next level (explained later).

    In battle, you’ll have 4 moves that you can use. Some moves do damage, some inflict status effects or change
    the stats of the user or the opponent, and some do both. Each move has a certain number of power points (PP)
    associated to it. After a Pokemon uses a move a certain num

    Each Pokémon has health, and the goal of the battle is to use your moves to do damage until the
    opposing Pokémon faints. If it's a trainer battle, there will be a series of 3-4 pokemon that come out, and
    you have to defeat them all in one go with your own Pokemon. If you can't defeat the opposing pokemon before yours
    die, then you lose the battle.

    The player will have 3-4 pokemon of their own. They can freely swap between them at any time during a battle
    to try and find pokemon with the best match-ups. Some moves types deal more damage based on the "Type" of the
    move and the type of the opponent. For example, a grass type move (like vine whip) will do super effective
    damage to a water or ground type pokemon (like wooper, who is both types). Each move that does damage and
    each pokemon has a type (sometimes 2 types for pokemon) assigned to it. If you want to see what these assigned
    types are, they're in the various constants classes in the enums_and_constants folder.

    If a player runs out of usable pokemon, they must go back to the healing space at the very top left of the screen
    marked by a red cross. This will heal all their current pokemon back to full health. Aside from that, the player's
    pokemon will be automatically healed once when the game goes from level 0 to level 1, and whenever they are
    given new pokemon at each subsequent level. If a trainer is not defeated, when you challenge them again,
    they will have fully healed as well.

    For the leveling system, there are 4 levels. At level 0, the trainers will not initiate battles, and you can only
    fight against wild pokemon. Once you defeat 3 pokemon, you level up to level 1. Now trainers will fight you
    with a set of 3 pokemon that are on the weaker side. After defeating 14 pokemon (including ones you fight in
    trainer battles), you'll get to level 2. Now the trainers have stronger pokemon. Finally, after 26 kills, the
    trainers get a final set of strong pokemon at level 3. After each level, your pokemon also get swapped for
    more powerful pokemon to make the fights fair. For testing, you can change the level thresholds in the
    constants class at lines 102, 103, and 104.

    The win condition of the game is beating all 3 level 3 trainers. Once you reach level 3 and all 3 of them
    have been defeated, the timelines will stop, ending the game and showing a big "YOU WIN!" label!


Design Choices:
    - Graphics: There are a ton of different graphics that I implemented. There's the player, the grass, the trainers,
      and the 19 pokemon (front and back images).

    - Data Structures: I use a ton of different data structures in this project. The simple ones are arrays, 2D arrays,
      ArrayLists, and some other ones, but for the ones that actually count, I used Queues. The pokemon that are stored
      for the player are held within a Queue, the pokemon stored for the enemy are in a queue, and the pokemon stored
      for a trainer are in a queue. This is so that you can easily add to the end of the queue while keeping the front
      element unaffected, and when the element (pokemon) in the front dies, you can just remove it, and the next
      pokemon slides in to take its place. I also use queues in my algorithm (explained later).

    - Polymorphism: The empty tile in the overworld is extended by the grass tile and the trainers. The main reason
      is for them to all have an initiateBattle method and setUpImage method that works regardless of the element
      being called. However, in retrospect, there's probably better ways to implement polymorphism in a better way.
      There are a few methods shared that are simplified instanceOfs, so it's not perfect. I originally wanted
      to have the Moves and Pokemon be interfaces, but having a new class for every one of the 19 pokemon
      and 30+ moves seemed like poor design. I could've done it, but it would've been ugly.

    - Enums: Instead of using a bunch of subclasses or things that extend interfaces, I used a number of different
      enums to store values for things like Types, Moves, etc. This allows for all of one type of the game to be
      stored in one class, which is a lot less messy than tons of different classes. It also allows me to give them
      clear names that help me reference them in other methods, and I can store arrays of these enums whenever I want
      as well.

    - Algorithms: There a few semi-complex algorithms used in the program. For instance, the switching part is tough,
      and the simple AI used for the opponent is a little tricky, but the main interesting algorithm is the grass
      generation. Initially, it was completely random with a basic algorithm to make it a higher chance to spawn a
      grass patch next to another (so semi-random, and that was cleared as good enough). However, I updated it to make
      it pretty much a BFS algorithm. It isn't searching for the shortest distance, but it spawns a random grass spot
      in the overworld's grid, then checks its neighbors continuously, just like BFS does. It puts these eligible
      neighbors (neighbors that aren't already grass and aren't off the grid) in a queue, and the while loop adds
      grass patches to those spots. After every grass is added the chance of the next grass block spawning decreases,
      so the patch stops growing eventually. This is done 3 times to create 3 patches of grass (these sometimes meld
      together, so they don't always look separate, but trust).

    - Images: all pokemon images were pulled from the pokemon database website. The sprites for the trainers and
              pokemon were also pulled from the game directly by an online user named ROYULTGOT

    - Some design things I would change if I had the time and some differences from the original game:
        - Obviously, I wasn't able to include everything from the original games, so here's some things that
          I either didn't include or are different
        - Rather than switching taking up your entire turn, you can freely switch between pokemon whenever you want
          and then use a move all in one turn. It makes it more important to know type match-ups and stuff.
        - Because of the change above, your stats dont reset when you switch out. If they did, you could just
          remove any bad stat changes by switching out and then switching back in. Stats only reset at the end of
          battles and when everything is reset at pokemon centers or level-ups.
        - There are only two status effects, burning and paralysis. Fire types can still be burned and electric
          types can still be paralyzed. Paralysis also doesn't lower speed.
        - Custom fonts. Couldn't get them to work...
        - I really wanted to make some other animations, such as transitions from battle to overworld, random
          encounters, and stuff like that, but I didn't have the time. They're in bells and whistles for a reason,
          but I was really hoping to add some of that to make the game seem more smooth. Oh well :(
        - Trainer encounters check the top left of the sprite, so if you're moving to the right or down, it won't
          really register until you're fully in the row. This is fine, but it's a little inconsistent.
        - Critical hits, trainers rotating, and an instruction panel are some basic things, but they
          would take a lot of time that I don't have rip :(

    - Key Inputs (in overworld)
        - UP, DOWN, LEFT, RIGHT arrows to move character

    - Key Inputs (in battle)
        - UP, DOWN, LEFT, RIGHT arrows to move selector to select moves/pokemon to switch in the UI
        - ENTER to select move/switch in pokemon and progress the text to see what happened
        - S to initiate switching (shows what pokemon you have to switch into)

    - Minimum Functionality
        - overworld grass generation (complete)
        - moveable player (complete)
        - battles (complete)
        - 2 wild encounters (complete)
        - 8 different moves (complete)
        - basic random AI (complete)
        - basic stats (hp/attack/speed) (complete)

    - Full Functionality
        - overworld generation grass + NPCs (complete)
        - intelligent AI supereffective/most damage (complete)
        - 10-12 different pokemon (complete)
        - 24 moves (complete)
        - healing/storing damage and PP (complete)
        - advanced stats (hp/attack/defense/speed) (complete)

    - Bells and Whistles:
        - immunities / 4x effectiveness (complete)
        - 13+ pokemon (complete)
        - 25+ moves (complete)
        - BFS world generation (complete)
        - low roll/high rolls (complete)
        - animations (not complete)
        - minimax AI (not complete)

Known Bugs:

    None that I know of.

Debug collaborators:

    Ross Goldbaum (What a legend. If you're a TA reading this, this man better get an automatic TA spot for CS15
    next fall. He's super chill, knows his stuff, and would be an excellent addition. His cartoon was also
    legendary cmon guys)

Hours Spent: This project took me around 55 hours to complete. -->
