import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

class Character {
    String name;
    double maxHp;
    double maxMana;
    double HP;
    double Mana;
    double Atk;
    double Def;
    double Speed;
    int Level;
    double Exp;
    double Coin;
    double Gem;
    List<Accessory> Acc = new ArrayList<>();
    Jobs currentJob;
    List<Monster> monsterList = new ArrayList<>();
    List<Skill> skillList = new ArrayList<>();
    double respawnCost = 50.0;


    int getLevel(){
        return Level;
    }

    double getMaxHp() {
        return maxHp;
    }

    double getMaxMana() {
        return maxMana;
    }

    double getHP() {
        return HP;
    }

    double getMana() {
        return Mana;
    }

    double getAtk() {
        return Atk;
    }

    double getDef() {
        return Def;
    }

    double getSpeed() {
        return Speed;
    }

    void setMaxHp(double maxHp) {
        this.maxHp = maxHp;
        this.HP = maxHp;
    }

    void setMaxMana(double maxMana) {
        this.maxMana = maxMana;
        this.Mana = maxMana;
    }

    void setAtk(double Atk) {
        this.Atk = Atk;
    }

    void setDef(double Def) {
        this.Def = Def;
    }

    void setSpeed(double Speed) {
        this.Speed = Speed;
    }

    public Character(String name) {
        this.name = name;
        this.Level = 1;
    }

    void setCurrentJob(Jobs newJob) {
        this.currentJob = newJob;
        if (this.currentJob != null) {
            this.currentJob.setStats(this);
            this.skillList = this.currentJob.setSkills();
        }
    }

    void equippedAccessory(Accessory newAcc) {
        if (newAcc == null) {
            return;
        }
        for (Accessory item : Acc) {
            if (item instanceof Ring && newAcc instanceof Ring) {
                IO.println(name + " already have Ring : " + item.getName());
                return;
            }
            if (item instanceof Boots && newAcc instanceof Boots) {
                IO.println(name + " already have Boots : " + item.getName());
                return;
            }
            if (item instanceof Rune && newAcc instanceof Rune) {
                IO.println(name + " already have Rune : " + item.getName());
                return;
            }
        }
        Acc.add(newAcc);
        IO.println(name + " equip " + newAcc.getName());
    }

    void unequipAccessory(Accessory currAcc) {
        if (Acc.remove(currAcc)) {
            IO.println(name + " unequip " + currAcc.getName());
        }
    }


    double getTotalAtk() {
        double total = this.Atk;
        for (Accessory item : Acc) {
            total += item.getBonusAtk();
        }
        return total;
    }

    double getTotalDef() {
        double total = this.Def;
        for (Accessory item : Acc) {
            total += item.getBonusDef();
        }
        return total;
    }

    double getTotalSpeed() {
        double total = this.Speed;
        for (Accessory item : Acc) {
            total += item.getBonusSpeed();
        }
        return total;
    }

    double getTotalMaxMana() {
        double total = this.maxMana;
        for (Accessory item : Acc) {
            total += item.getBonusMana();
        }
        return total;
    }

    void encounterMonster(Monster monster) { // single
        if (monster != null) {
            monsterList.add(monster);
            IO.println(name + " encountered " + monster.getName()
                    + " (HP: " + monster.getHp() + ")");
        }
    }

    void encounterMonsters(List<? extends Monster> monsters) { // multi
        if (monsters != null) {
            monsterList.addAll(monsters);
        }
    }

    private Rune findEquippedRune() {
        for (Accessory item : Acc) {
            if (item instanceof Rune r) {
                return r;
            }
        }
        return null;
    }

    public void claimRewards(Monster defeated) {
        if (defeated == null || !defeated.isDead()) {
            return;
        }
        double coins = defeated.dropCoins();
        double gems = defeated.dropGems();
        double exp = defeated.dropExp();

        this.Coin += coins;
        this.Gem += gems;
        IO.println(name + " defeated " + defeated.getName()
                + " -> Gained " + coins + " Coins, " + gems + " Gems, " + exp + " EXP!");
        gainExp(exp);

        Rune droppedRune = defeated.dropRune();
        if (droppedRune != null) {
            IO.println(" <!> RARE DROP! <!> " + defeated.getName() + " dropped " + droppedRune.getName()
                    + " (+" + droppedRune.getBonusMana() + " MaxMana)!");

            Rune currentRune = findEquippedRune();
            if (currentRune == null) {
                equippedAccessory(droppedRune); // no Rune -> ใส่ให้เลย
            } else {
                IO.println("You already have: " + currentRune.getName() + " (+" + currentRune.getBonusMana() + " MaxMana)");
                IO.println("New drop:         " + droppedRune.getName() + " (+" + droppedRune.getBonusMana() + " MaxMana)");
                IO.println("Replace your current Rune? (y/n): ");

                Scanner scanner = new Scanner(System.in);
                String choice = scanner.nextLine().trim().toLowerCase();

                if (choice.equals("y") || choice.equals("yes")) {
                    unequipAccessory(currentRune);
                    equippedAccessory(droppedRune);
                } else {
                    IO.println(name + " kept " + currentRune.getName() + ".");
                }
            }
        }
    }

    public void gainExp(double amount) {
        if (amount <= 0) return;
        this.Exp += amount;
        double expNeeded = this.Level * 100.0;
        while (this.Exp >= expNeeded) {
            this.Exp -= expNeeded;
            this.Level++;
            this.maxHp += 20;
            this.maxMana += 10;
            this.Atk += 5;
            this.Def += 3;
            this.HP = this.maxHp;
            this.Mana = getTotalMaxMana();
            IO.println(">>>> " + name + " leveled up to Lv." + this.Level + "!");
            expNeeded = this.Level * 100.0;
        }
    }

    public boolean isDead() {
        return this.HP <= 0;
    }

    public void takeDamage(double rawDamage) {
        double finalDamage = Math.max(1.0, rawDamage - getTotalDef());
        this.HP = Math.max(0.0, this.HP - finalDamage);
        IO.println(this.name + " took " + finalDamage + " dmg! (HP: " + this.HP + "/" + this.maxHp + ")");
    }

    public boolean respawn() {
        if (!isDead()) {
            IO.println(name + " is still alive! No need to respawn.");
            return false;
        }

        double respawnCostPerLevel = respawnCost * this.Level;
        if (this.Coin < respawnCostPerLevel) {
            IO.println(name + " doesn't have enough Coin to respawn! (need " + respawnCostPerLevel + " Coins, have " + this.Coin + ")");
            return false;
        }

        this.Coin -= respawnCostPerLevel;
        this.HP = this.maxHp;
        this.Mana = getTotalMaxMana();
        IO.println(name + " paid " + respawnCostPerLevel + " Coins and respawned! (HP: " + this.HP + ", Mana: " + this.Mana + ")");
        return true;
    }

    public void battlesWith(Monster monster) {
        if (monster == null) {
            IO.println("No monster to battles with!!");
            return;
        }
        if (monster.isDead()) {
            IO.println(monster.getName() + " is already defeated!!");
            return;
        }
        if (isDead()) {
            IO.println(name + " is dead! Attempting to respawn...");
            if (!respawn()) {
                return;
            }
        }

        if (!monsterList.contains(monster)) {
            monsterList.add(monster);
        }

        IO.println("=== Battle Start: " + name + " vs " + monster.getName() + " ===");
        IO.println("");

        while (!isDead() && !monster.isDead()) {
            // 1. Player atk
            monster.takeDamage(getTotalAtk());
            if (monster.isDead()) {
                IO.println("Congratulation! " + monster.getName() + " has been defeated!!");
                claimRewards(monster);
                monsterList.remove(monster);
                break;
            }

            // 2. Monster atk back
            takeDamage(monster.getAtk());
            if (isDead()) {
                IO.println(name + " has been defeated by " + monster.getName() + "!!");
                respawn();
                break;
            }
        }
        IO.println("");
        IO.println("=== Battle End ===");
    }
}
//---------------------------------------------//
interface Jobs{
    void setStats(Character character);
    List<Skill> setSkills();
}
class Mage implements Jobs{
    @Override
    public void setStats(Character character) {
        character.setMaxHp(100);
        character.setMaxMana(200);
        character.setAtk(25);
        character.setDef(30);
        character.setSpeed(40);
    }

    @Override
    public List<Skill> setSkills() {
        List<Skill> skills = new ArrayList<>();
        // เพิ่มสกิลของ Mage
        Skill first = new Skill("Fire Ball!", SkillType.DAMAGE, 70, 80);
        Skill second = new Skill ("Water Gun!", SkillType.DAMAGE,30, 40);
        Skill third = new Skill ("Crucio!", SkillType.DAMAGE, 20, 20);
        skills.add(first);
        skills.add(second);
        skills.add(third);
        return skills;
    }
}
class Knight implements Jobs{
    @Override
    public void setStats(Character character) {
        character.setMaxHp(200);
        character.setMaxMana(60);
        character.setAtk(50);
        character.setDef(50);
        character.setSpeed(60);
    }

    @Override
    public List<Skill> setSkills() {
        List<Skill> skills = new ArrayList<>();
        // เพิ่มสกิลของ Knight
        Skill first = new Skill("Protective Shield!", SkillType.SHIELD, 20, 40);
        Skill second = new Skill ("Slash!", SkillType.DAMAGE, 60, 20 );
        Skill third = new Skill ("Potion!", SkillType.HEAL, 15, 20);
        skills.add(first);
        skills.add(second);
        skills.add(third);
        return skills;
    }
}
class Bard implements Jobs{
    @Override
    public void setStats(Character character) {
        character.setMaxHp(120);
        character.setMaxMana(150);
        character.setAtk(10);
        character.setDef(40);
        character.setSpeed(50);
    }

    @Override
    public List<Skill> setSkills() {
        List<Skill> skills = new ArrayList<>();
        // เพิ่มสกิลของ Bard
        Skill first = new Skill("Heal Melody!", SkillType.HEAL, 50, 70);
        Skill second = new Skill ("Atk Note!", SkillType.DAMAGE, 20, 40);
        Skill third = new Skill ("Rush E!", SkillType.DAMAGE, 100, 150);
        skills.add(first);
        skills.add(second);
        skills.add(third);
        return skills;
    }
}
//----------------------------------------------------------------------------------//
enum SkillType {
    DAMAGE,
    HEAL,
    SHIELD
}
class Skill{
    String skillName;
    SkillType type;
    double power;
    double cost;

    String getSkillName() {
        return skillName;
    }

    public Skill(String skillName, SkillType type, double power, double cost){ // construct a SKILL
        this.skillName = skillName;
        this.type = type;
        this.power = power;
        this.cost = cost;
    }

    public void use(Character caster, int targetIndex) {
        if (caster == null) {
            return;
        }
        if (caster.isDead()) {
            IO.println(caster.name + " is dead and cannot use " + skillName + "! Attempting to respawn...");
            caster.respawn();
            return;
        }
        if (caster.Mana < cost) {
            IO.println(caster.name + " doesn't have enough mana to cast : " + skillName);
            return;
        }

        switch (type) {
            case DAMAGE -> {
                if (caster.monsterList.isEmpty()) {
                    IO.println(caster.name + " has no Monster to Attack!!");
                    return;
                }
                if (targetIndex < 0 || targetIndex >= caster.monsterList.size()) {
                    IO.println("Invalid target index!!");
                    return;
                }

                caster.Mana -= cost;
                Monster target = caster.monsterList.get(targetIndex);
                double rawDamage = caster.getTotalAtk() + power;

                IO.println(caster.name + " use " + skillName + " on >> " + target.getName() + "!!");
                target.takeDamage(rawDamage);

                if (target.isDead()) {
                    IO.println("Congratulation! " + target.getName() + " has been defeated!!");
                    caster.claimRewards(target);
                    caster.monsterList.remove(targetIndex);
                }
            }
            case HEAL -> {
                caster.Mana -= cost;
                caster.HP = Math.min(caster.maxHp, caster.HP + power);
                IO.println(caster.name + " uses " + skillName + " to Heal +" + power + " (HP: " + caster.HP + "/" + caster.maxHp + ")");
            }
            case SHIELD -> {
                caster.Mana -= cost;
                caster.Def += power;
                IO.println(caster.name + " uses " + skillName + " to Shield +" + power + " (Def: " + caster.Def + ")");
            }
        }
    }
}
//----------------------------------------------------------------------------------//
enum MaterialTier {
    WOOD("Wood", 1.0),
    IRON("Iron", 1.5),
    GOLD("Gold", 2.0),
    DIAMOND("DIAMOND", 3.0);

    private final String label;
    private final double multiplier;

    MaterialTier(String label, double multiplier) {
        this.label = label;
        this.multiplier = multiplier;
    }

    public String getLabel() {
        return label;
    }

    public double getMultiplier() {
        return multiplier;
    }
}

interface Accessory{
        String getName();
        double getBonusAtk();
        double getBonusDef();
        double getBonusSpeed();
        double getBonusMana();
        int getLevel();
        void enchantAccessory(Character character);
}
class Ring implements Accessory{
    private double atk;
    private double def;
    private int level;
    private MaterialTier tier;
    public Ring (MaterialTier tier, double Atk, double Def){
        this.tier = tier;
        this.atk = Atk;
        this.def = Def;
        this.level = 1;
    }
    public static Ring woodRing() {
        return new Ring(MaterialTier.WOOD, 5.0, 2.0);
    }

    public static Ring ironRing() {
        return new Ring(MaterialTier.IRON, 10.0, 5.0);
    }

    public static Ring goldRing() {
        return new Ring(MaterialTier.GOLD, 18.0, 9.0);
    }

    public static Ring diamondRing() {
        return new Ring(MaterialTier.DIAMOND, 30.0, 17.0);
    }
    public double getSuccessRate() {
        double rate = 100.0 - ((level - 1) * 15.0);
        if (tier == MaterialTier.IRON) {
            rate -= 5.0;
        } else if (tier == MaterialTier.GOLD) {
            rate -= 10.0;
        } else if (tier == MaterialTier.DIAMOND) {
            rate -= 20.0;
        }
        return Math.max(15.0, rate);
    }
    @Override public String getName() { return tier.getLabel() + " Ring +" + level; }
    @Override public double getBonusAtk() { return atk * tier.getMultiplier() * (1 + (level - 1) * 0.25); }
    @Override public double getBonusDef() { return def * tier.getMultiplier() * (1 + (level - 1) * 0.25); }
    @Override public double getBonusSpeed() { return 0; }
    @Override public double getBonusMana() { return 0; }
    @Override public int getLevel() {return level;}
    @Override public void enchantAccessory(Character character) {
        if (character == null) {
            return;
        }
        if (level >= 5) {
            IO.println(getName() + " reached max Level: 5  already!");
            return;
        }

        double coinCost = level * 20.0 * tier.getMultiplier();
        double gemCost = level * 5.0;

        if (character.Coin < coinCost || character.Gem < gemCost) {
            IO.println("not Enough Materials! " + getName()
                    + " (need Coin: " + coinCost + ", Gem: " + gemCost + ")");
            return;
        }

        character.Coin -= coinCost;
        character.Gem -= gemCost;

        double successRate = getSuccessRate();
        double roll = ThreadLocalRandom.current().nextDouble(0.0, 100.0);

        IO.println("Forging " + getName() + " (Success Chance: " + successRate + " %)");

        if (roll < successRate) {
            level++;
            IO.println(getName() + " has been Forge Successfully!! " );
        }
        else {
            IO.println(getName() + " forging failed... " );
        }
        return;
    }
}


class Boots implements Accessory {
    private double speed;
    private int level;
    private MaterialTier tier;

    public Boots(MaterialTier tier, double speed) {
        this.tier = tier;
        this.speed = speed;
        this.level = 1;
    }

    public static Boots rustyBoots() { return new Boots(MaterialTier.WOOD, 10.0); }

    public static Boots cleanBoots() { return new Boots(MaterialTier.IRON, 12.0); }

    public static Boots goldenBoots() { return new Boots(MaterialTier.GOLD, 15.0); }

    public static Boots diamondBoots() { return new Boots(MaterialTier.DIAMOND, 20.0); }

    public double getSuccessRate() {
        double rate = 100.0 - ((level - 1) * 15.0);
        if (tier == MaterialTier.IRON) {
            rate -= 5.0;
        } else if (tier == MaterialTier.GOLD) {
            rate -= 10.0;
        } else if (tier == MaterialTier.DIAMOND) {
            rate -= 20.0;
        }
        return Math.max(15.0, rate);
    }

    @Override public String getName() { return tier.getLabel() + " Boots +" + level; }
    @Override public double getBonusAtk() { return 0; }
    @Override public double getBonusDef() { return 0; }
    @Override public double getBonusSpeed() { return speed * tier.getMultiplier() * (1 + (level - 1) * 0.25); }
    @Override public double getBonusMana() { return 0; }
    @Override public int getLevel() { return level; }
    @Override public void enchantAccessory(Character character) {
        if (character == null) {
            return;
        }
        if (level >= 5) {
            IO.println(getName() + " reached max Level: 5 already!");
            return;
        }

        double coinCost = level * 20.0 * tier.getMultiplier();
        double gemCost = level * 5.0;

        if (character.Coin < coinCost || character.Gem < gemCost) {
            IO.println("Not enough materials! " + getName()
                    + " (need Coin: " + coinCost + ", Gem: " + gemCost + ")");
            return;
        }

        character.Coin -= coinCost;
        character.Gem -= gemCost;

        double successRate = getSuccessRate();
        double roll = ThreadLocalRandom.current().nextDouble(0.0, 100.0);

        IO.println("Forging " + getName() + " (Success Chance: " + successRate + " %)");

        if (roll < successRate) {
            level++;
            IO.println(getName() + " has been Forge Successfully!! ");
        } else {
            IO.println(getName() + " forging failed...");
        }
    }
}

class Rune implements Accessory {
    private double mana;
    private int level;
    private MaterialTier tier;

    public Rune(MaterialTier tier, double mana) {
        this.tier = tier;
        this.mana = mana;
        this.level = 1;
    }

    public static Rune woodRune() { return new Rune(MaterialTier.WOOD, 8.0); }

    public static Rune ironRune() { return new Rune(MaterialTier.IRON, 12.0); }

    public static Rune goldRune() { return new Rune(MaterialTier.GOLD, 16.0); }

    public static Rune diamondRune() { return new Rune(MaterialTier.DIAMOND, 20.0); }

    public double getSuccessRate() {
        double rate = 100.0 - ((level - 1) * 15.0);
        if (tier == MaterialTier.IRON) {
            rate -= 5.0;
        } else if (tier == MaterialTier.GOLD) {
            rate -= 10.0;
        } else if (tier == MaterialTier.DIAMOND) {
            rate -= 20.0;
        }
        return Math.max(15.0, rate);
    }

    @Override public String getName() { return tier.getLabel() + " Rune +" + level; }
    @Override public double getBonusAtk() { return 0; }
    @Override public double getBonusDef() { return 0; }
    @Override public double getBonusSpeed() { return 0; }
    @Override public double getBonusMana() { return mana * tier.getMultiplier() * (1 + (level - 1) * 0.25); }
    @Override public int getLevel() { return level; }
    @Override public void enchantAccessory(Character character) {
        if (character == null) {
            return;
        }
        if (level >= 5) {
            IO.println(getName() + " reached max Level: 5 already!");
            return;
        }

        double coinCost = level * 20.0 * tier.getMultiplier();
        double gemCost = level * 5.0;

        if (character.Coin < coinCost || character.Gem < gemCost) {
            IO.println("Not enough materials! " + getName()
                    + " (need Coin: " + coinCost + ", Gem: " + gemCost + ")");
            return;
        }

        character.Coin -= coinCost;
        character.Gem -= gemCost;

        double successRate = getSuccessRate();
        double roll = ThreadLocalRandom.current().nextDouble(0.0, 100.0);

        IO.println("Forging " + getName() + " (Success Chance: " + successRate + " %)");

        if (roll < successRate) {
            level++;
            IO.println(getName() + " has been Forge Successfully!! ");
        } else {
            IO.println(getName() + " forging failed...");
        }
    }
}
//--------------------Monster-------------------------//
interface Monster {
    String getName();
    double getHp();
    double getAtk();
    double getDef();
    int getLevel();
    void takeDamage(double rawDamage);
    boolean isDead();
    double dropCoins();
    double dropGems();
    double dropExp();
    default Rune dropRune() {
        return null; // Slime not Dropping Rune
    }
}

    class Slime implements Monster {
        private final String name;
        private double hp;
        private final double maxHp;
        private final double atk;
        private final double def;
        private final int level;

        public Slime(double baseHp, double baseAtk, double baseDef, int level) {
            this("Slime", baseHp, baseAtk, baseDef, level);
        }

        protected Slime(String name, double baseHp, double baseAtk, double baseDef, int level) {
            double scale = 1.0 + (Math.max(1, level) - 1) * 0.25;
            this.name = name;
            this.level = Math.max(1, level);
            this.maxHp = baseHp * scale;
            this.hp = this.maxHp;
            this.atk = baseAtk * scale;
            this.def = baseDef * scale;
        }

        @Override public String getName() { return name + " (Lv." + level + ")"; }
        @Override public double getHp() { return hp; }
        @Override public double getAtk() { return atk; }
        @Override public double getDef() { return def; }
        @Override public int getLevel() { return level; }
        @Override public boolean isDead() { return hp <= 0; }

        @Override
        public void takeDamage(double rawDamage) {
            double finalDamage = Math.max(1.0, rawDamage - this.def);
            this.hp = Math.max(0.0, this.hp - finalDamage);
            IO.println(getName() + " took " + finalDamage + " dmg! (HP: " + this.hp + "/" + this.maxHp + ")");
        }

        @Override public double dropCoins() { return 15.0 * level; }
        @Override public double dropGems() { return 0.0; } // Slime ทั่วไปไม่ดรอป Gem
        @Override public double dropExp() { return 25.0 * level; }
    }

    class KingSlime extends Slime {
        private static final int MinionCount = 4;
        private boolean hasDuplicated = false;

        public KingSlime(double baseHp, double baseAtk, double baseDef, int level) {
            super("King Slime", baseHp, baseAtk, baseDef, level);
        }

        public List<Slime> duplication() {
            if (isDead() || this.hasDuplicated) {
                return List.of();
            }
            this.hasDuplicated = true;
            List<Slime> minions = new ArrayList<>();
            for (int i = 0; i < MinionCount; i++) {
                minions.add(new Slime(20, 20, 5, Math.max(1, getLevel() - 1)));
            }
            IO.println(getName() + " duplicated " + MinionCount + " mini slimes!!");
            return minions;
        }

        @Override public double dropCoins() { return super.dropCoins() * 5.0; }
        @Override public double dropGems() { return 10.0 * getLevel(); }
        @Override public double dropExp() { return super.dropExp() * 4.0; }
        @Override public Rune dropRune() {
            if (!isDead()) {
                return null;
            }
            double roll = ThreadLocalRandom.current().nextDouble(0.0, 100.0);

            if (roll < 10.0) {
                return Rune.diamondRune(); // 10% Diamond Rune
            } else if (roll < 40.0) {
                return Rune.goldRune();    // 30% Gold Rune
            }
            return null;                   // 60% nothing drop
        }
    }


