import java.util.List;

public class Main {
    public static void main(String[] args) {
        IO.println("=== TEST 1: Character & Job Setup ===");
        Character hero = new Character("Arthur");
        hero.setCurrentJob(new Knight());
        IO.println("Hero: " + hero.name + " | HP: " + hero.getHP() + "/" + hero.getMaxHp()
                + " | Mana: " + hero.getMana() + "/" + hero.getMaxMana()
                + " | ATK: " + hero.getAtk() + " | DEF: " + hero.getDef() + " | SPD: " + hero.getSpeed() + " | LEVEL: " + hero.getLevel());
        IO.println("Skills count: " + hero.skillList.size());

        IO.println("");
        IO.println("=== TEST 2: Accessory Equip / Duplicate Check / Unequip ===");
        Ring woodRing = Ring.woodRing();
        Ring ironRing = Ring.ironRing();
        Boots boots = Boots.rustyBoots();
        Rune rune = Rune.woodRune();

        hero.equippedAccessory(woodRing);
        hero.equippedAccessory(ironRing); // ต้องใส่ซ้ำไม่ได้ (already have Ring)
        hero.equippedAccessory(boots);
        hero.equippedAccessory(rune);
        hero.equippedAccessory(null);     // กัน NullPointerException

        IO.println("Total ATK: " + hero.getTotalAtk()
                + " | Total DEF: " + hero.getTotalDef()
                + " | Total SPD: " + hero.getTotalSpeed()
                + " | Total MaxMana: " + hero.getTotalMaxMana());

        hero.unequipAccessory(woodRing);
        hero.equippedAccessory(ironRing); // ถอดอันเก่าแล้วต้องใส่ ironRing ได้
        IO.println("New Total ATK: " + hero.getTotalAtk());

        IO.println("");
        IO.println("=== TEST 3: Accessory Upgrade ===");
        ironRing.enchantAccessory(hero); // Coin/Gem เป็น 0 -> ต้องตีบวกไม่ได้

        hero.Coin = 200;
        hero.Gem = 30;
        ironRing.enchantAccessory(hero); // ลองตีบวกจริง
        boots.enchantAccessory(hero);
        rune.enchantAccessory(hero);
        IO.println("After upgrade -> Coin: " + hero.Coin + ", Gem: " + hero.Gem);

        IO.println("");
        IO.println("=== TEST 4: Encounter Monster & KingSlime Duplication ===");
        Slime slime1 = new Slime(50, 15, 5, 1);
        KingSlime kingSlime = new KingSlime(120, 35, 15, 2);

        hero.encounterMonster(slime1);
        hero.encounterMonster(kingSlime);

        List<Slime> minions = kingSlime.duplication();
        hero.encounterMonsters(minions);
        IO.println("Total monsters after duplicate: " + hero.monsterList.size());

        List<Slime> secondWave = kingSlime.duplication();
        IO.println("Second duplication size (should be 0): " + secondWave.size());

        IO.println("");
        IO.println("=== TEST 5: Skill.use() & Might Error Cases ===");
        // สกิลของ Knight: [0]=Protective Shield (cost 40), [1]=Slash (cost 20), [2]=Potion (cost 20)
        Skill shield = hero.skillList.get(0);
        Skill slash = hero.skillList.get(1);
        Skill heal = hero.skillList.get(2);

        slash.use(hero, 99); // targetIndex เกินขอบเขต
        slash.use(hero, 0);  // ตี Slime ตัวแรก
        slash.use(hero, 0);  // ตีซ้ำจนตาย
        shield.use(hero, 0); // ใช้บัฟเกราะ
        heal.use(hero, 0);   // ลองฮีล

        IO.println("");
        IO.println("=== TEST 6: Turn-Based Battle & Respawn ===");
        hero.battlesWith(kingSlime); // สู้กับบอส

        //ังคับให้ตัวละครตายตอนมีเงินพอ respawn
        IO.println("");
        IO.println("--- Test Respawn WITH enough Coin ---");
        hero.Coin = 150;
        Monster superBoss = new KingSlime(500, 999, 50, 5);
        hero.battlesWith(superBoss); // โดนตีตาย

        //บังคับให้ตัวละครตายตอนเงิน ไม่พอ respawn
        IO.println("");
        IO.println("--- Test Respawn WITHOUT enough Coin ---");
        hero.Coin = 0;
        hero.battlesWith(superBoss); // โดนตีตาย -> เงินไม่พอ respawn() ไม่สำเร็จ
        slash.use(hero, 0);       // ใช้สกิลไม่ได้เพราะตายอยู่

        IO.println("");
        IO.println("=== ALL TESTS FINISHED ===");
        IO.println("Final Stats -> Lv." + hero.Level + " | HP: " + hero.getHP()
                + " | Coin: " + hero.Coin + " | Gem: " + hero.Gem
                + " | Remaining Monsters: " + hero.monsterList.size());


        IO.println("");
        IO.println("\n=== TEST 7: KingSlime Rare Rune Drop & Swap Prompt ===");

        // get hero Ready!
        hero.Coin = 500;
        hero.respawn();
        hero.setAtk(500);

        // have Rune Already
        Rune oldRune = Rune.woodRune();
        hero.unequipAccessory(rune); // if have Rune from TEST2 unequip it
        hero.equippedAccessory(oldRune);

        // Loop จน Rune ดรอปจริง ( 40% per kingSlime: 10% Diamond + 30% Gold)
        boolean gotDrop = false;
        int attempt = 0;
        while (!gotDrop && attempt < 15) {
            attempt++;
            KingSlime lootBoss = new KingSlime(50, 10, 5, 2);
            IO.println("");
            IO.println("[Attempt #" + attempt + "] Fighting " + lootBoss.getName() + "...");

            hero.battlesWith(lootBoss);

            if (attempt >= 5 && hero.getTotalMaxMana() > oldRune.getBonusMana() + hero.getMaxMana()) {
                gotDrop = true;
            }
        }

        IO.println("Total MaxMana after Rune drop test: " + hero.getTotalMaxMana());
    }
}