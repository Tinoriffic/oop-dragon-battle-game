public class Dragon extends Character {
    protected boolean rageMode = false;

    public Dragon(String name) {
        super(name, 300, 25, 15);
    }

    @Override
    protected double useSpecialAbility(Character target) {
        double damageDealt = target.takeDamage(getAttackPower() * 2);
        System.out.println("🔥 " + getName() + " unleashes FIRE BREATH dealing " + damageDealt + " damage!");
        return damageDealt;
    }

    @Override
    protected String getStats() {
        return "🐉  " + getName() + "\n ❤️  HP: " + getCurrentHP() + "/" + getMaxHP() +
        " | ⚔️  ATK: " + getAttackPower() + " | 🛡️  DEF " + getDefense() + "\n🌱 Level: " + getLevel();
    }

    protected void enrage() {
        System.out.println("⚡ " + getName() + " eyes' glow red... RAGE MODE ACTIVATED! Dragon's ATK increases by 10.");
        setAttackPower(getAttackPower() + 10);
    }
}