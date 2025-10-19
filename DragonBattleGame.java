public class DragonBattleGame {
        public static void main(String[] args) {
        Hero warrior = new Hero("Talon the Brave");
        Hero strongWarrior = new Hero("Cinder the Great", 200, 25, 15, 50);
        Dragon dragon = new Dragon("Corrupted Code Dragon");

        BattleArena arena = new BattleArena();
        arena.startBattle(warrior, dragon);
    }
}
