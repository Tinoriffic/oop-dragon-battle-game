abstract class Character {
    private String name;
        
    private double currentHP;
    private double maxHP;
        
    private double attackPower;
    private double defense;
    private int level;

    private double damageDealt = 0;
    private double damageBlocked = 0;

    public Character(String name, int maxHP, int attackPower, int defense) {
        this.name = name;
        this.maxHP = maxHP;
        this.attackPower = attackPower;
        this.defense = defense;
        currentHP = maxHP;
        level = 1;
    }

    protected double takeDamage(double damage) {
        double damageBlocked = defense * 0.2;
        this.damageBlocked = damageBlocked + this.damageBlocked;
        
        double actualDamage = damage - damageBlocked;
        currentHP = currentHP - actualDamage;
        return actualDamage;
    }

    protected void healHP(double hp) {
        if (currentHP + hp > maxHP) {
            currentHP = maxHP;
        }
        else {
            currentHP = currentHP + hp;
        }
    }

    protected double attack(Character target) {
        double damageDealt = target.takeDamage(attackPower);
        System.out.println("💥 " + getName() + " strikes at " + target.getName() + " dealing " + damageDealt + " damage!");
        return damageDealt;
    }

    protected boolean isAlive() {
        return currentHP > 0;
    }

    abstract String getStats();

    protected String getName() {
        return name;
    }

    protected double getCurrentHP() {
        return currentHP;
    }

    protected double getMaxHP() {
        return maxHP;
    }

    protected double getAttackPower() {
        return attackPower;
    }

    protected void setAttackPower(double attackPower) {
        this.attackPower = attackPower;
    }

    protected double getDefense() {
        return defense;
    }

    protected double getLevel() {
        return level;
    }

    protected double getTotalDamageBlocked() {
        return damageBlocked;
    }

    abstract double useSpecialAbility(Character target);       
}
