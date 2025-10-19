import java.util.Random;
import java.util.Scanner;

public class BattleArena {
    private Random rand = new Random();
    private Scanner scanner = new Scanner(System.in);
    private int turnCounter = 1;
    private double totalDamageDealt = 0;
    private String performance;
    //private double totalDamageBlocked = 0;
    
    protected void startBattle(Hero hero, Dragon dragon) {
        displayBattleStart(hero, dragon);
        while (hero.isAlive() && dragon.isAlive()) {
            // Hero's Turn
            boolean turnConsumed = executeTurn(hero, dragon, true);
            if (turnConsumed) turnCounter++;

            if (!dragon.isAlive()) {
                performance = "EXCELLENT";
                displayVictory(hero);
                break;
            }
            System.out.println(dragon.getName() + "'s HP: " + dragon.getCurrentHP());

            // Dragon's turn
            turnConsumed = executeTurn(dragon, hero, false);
            if (turnConsumed) turnCounter++;

            if (!hero.isAlive()) {
                performance = "DEPRESSING";
                displayDefeat(hero);
                break;
            }
            System.out.println(hero.getName() + "'s HP: " + hero.getCurrentHP());

            if (dragon.getCurrentHP() < 100) {
                dragon.enrage();
            }


        }
    }

    protected void displayBattleStart(Hero hero, Dragon dragon) {
        System.out.println("On a little island there exists a large, red fire-breathing dragon that flies over and terrorizes a village just north of the volcano. Tired and desperate, one of the villagers forged his sword and trained endlessly hoping to one day take down this creature. It would be an impressive feat, given that the corrupted dragon stood at a staggering 40 feet and flew around tormenting any being that crossed it's path.");
        System.out.println("The day finally came where the young hero" + hero.getName() + " challenged " + dragon.getName() + " to a duel.");
        System.out.println("===========================================");
        System.out.println("THE OOP DRAGON BATTLE BEGINS!");
        System.out.println("===========================================");
        System.out.println();
        System.out.println(hero.getStats());
        System.out.println(dragon.getStats());
    }

    protected boolean executeTurn(Character attacker, Character defender, boolean isHero) {            
        if (isHero) {
            while (true) {
                System.out.println("TURN " + turnCounter + " - Your Move!");
                System.out.println("[1] Attack  [2] Heroic Strike  [3] Drink Potion  [4] View Stats");
                System.out.println("Choose your action: _");
                int userChoice = scanner.nextInt();

                switch (userChoice) {
                    case 1:
                        totalDamageDealt = attacker.attack(defender) + totalDamageDealt;
                        return true;
                    case 2:
                        totalDamageDealt = attacker.useSpecialAbility(defender) + totalDamageDealt;
                        return true;
                    case 3:
                        ((Hero) attacker).drinkPotion();
                        break;
                    case 4:
                        System.out.println(attacker.getStats());
                        break;
                    default:
                        System.out.println("Invalid input! Please choose 1-4.");
                }
            }
        }

        else {
            System.out.println("TURN " + turnCounter + " - Dragon's Move!");
            
            // 100 - 150 HP = 50% chance of crit strike
            if (attacker.getCurrentHP() >= 100 && attacker.getCurrentHP() <= 150) {
                int criticalHitRoll = rand.nextInt(2);
                if (criticalHitRoll == 1) {
                    attacker.useSpecialAbility(defender);
                }
                else {
                    attacker.attack(defender);
                }
            }
            // Below 100 HP = 100% chance of crit strike
            else if (attacker.getCurrentHP() < 100) {
                attacker.useSpecialAbility(defender);
            }
            // Above 150 HP = 0% chance of crit strike
            else {
                attacker.attack(defender);
            }
            
            return true;
        }
    }

    protected void displayVictory(Character winner) {
        System.out.println("===========================================");
        System.out.println("🏆 LEGENDARY VICTORY! 🏆");
        System.out.println("===========================================");
        System.out.println("The Corrupted Code Dragon falls to its knees!");
        System.out.println("\"You... have mastered... true OOP...\" it whispers.");
        System.out.println();
        System.out.println("The dragon dissolves into pure light, and from its essence, you forge the key to Algorithm Mountains!");
        System.out.println();
        displayBattleStats(winner);
        System.out.println();
        System.out.println("The journey continues, Champion...");
        System.out.println("===========================================");
    }

    protected void displayDefeat(Character loser) {
        System.out.println("===========================================");
        System.out.println("🤕 EPIC DEFEAT. 🤕");
        System.out.println("===========================================");
        System.out.println("The OOP Dragon continues to torment the villagers of Volcanic Isla.");
        System.out.println();
        displayBattleStats(loser);
        System.out.println();
        System.out.println("Try again next time...");
        System.out.println("===========================================");
    }

    protected void displayBattleStats(Character hero) {
        System.out.println("BATTLE STATISTICS:");
        System.out.println("⚔️ Turns Survived: " + turnCounter);
        System.out.println("💪 Damage Dealt: " + totalDamageDealt);
        System.out.println("🛡️ Damage Blocked: " + hero.getTotalDamageBlocked());
        System.out.println("🧪 Potions Used: " + ((Hero) hero).getPotionsUsed());
        System.out.println("⭐ Performance: " + performance);
    }
}