public class Hero extends Character {
    private int potionCount = 3;
    private int potionsUsed = 0;
    private double potionStrength = 30;

    public Hero(String name) {
        super(name, 100, 20, 10);
    }

    public Hero(String name, int maxHP, int attackPower, int defense) {
        super(name, maxHP, attackPower, defense);
    }

    public Hero(String name, int maxHP, int attackPower, int defense, int potionStrength) {
        super(name, maxHP, attackPower, defense);
        this.potionStrength = potionStrength;
    }

    @Override
    protected double useSpecialAbility(Character target) {
        double damageDealt = target.takeDamage(getAttackPower() * 1.5);
        System.out.println("🗡️  " + getName() + " uses Heroic Strike, plunging his sword against " + target.getName() + ", dealing " + damageDealt + " damage!");
        return damageDealt;
    }

    @Override
    protected String getStats() {
        return "⚔️  " + getName() + "\n ❤️  HP: " + getCurrentHP() + "/" + getMaxHP() +
        " | ⚔️  ATK: " + getAttackPower() + " | 🛡️  DEF " + getDefense() + "\n🌱 Level: " + getLevel() +
        "\n🧪 Potions: " + potionCount;
    }

    protected void drinkPotion() {
        if (potionCount >= 1) {
            healHP(potionStrength);
            potionCount--;
            potionsUsed++;
            System.out.println("🩹 " + getName() + " drinks a potion healing for " + potionStrength + ".");
        }
        else {
            System.out.println("No health pots left!");
        }
    }

    public int getPotionsUsed() {
        return potionsUsed;
    }
}
