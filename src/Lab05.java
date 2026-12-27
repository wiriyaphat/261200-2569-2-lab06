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

    /**
     * คืนค่าระดับเลเวลปัจจุบันของตัวละคร
     *
     * @requires -
     * @return ค่า {@code this.Level} ปัจจุบัน
     */
    int getLevel(){
        return Level;
    }

    /**
     * คืนค่าพลังชีวิตสูงสุดพื้นฐานของตัวละคร
     *
     * @requires -
     * @return ค่า {@code this.maxHp}
     */
    double getMaxHp() {
        return maxHp;
    }

    /**
     * คืนค่ามานาสูงสุดพื้นฐานของตัวละคร (ไม่รวมโบนัสจากเครื่องประดับ)
     *
     * @requires -
     * @return ค่า {@code this.maxMana}
     */
    double getMaxMana() {
        return maxMana;
    }

    /**
     * คืนค่าพลังชีวิตปัจจุบันของตัวละคร
     *
     * @requires -
     * @return ค่า {@code this.HP} ปัจจุบัน
     */
    double getHP() {
        return HP;
    }

    /**
     * คืนค่ามานาปัจจุบันของตัวละคร
     *
     * @requires -
     * @return ค่า {@code this.Mana} ปัจจุบัน
     */
    double getMana() {
        return Mana;
    }

    /**
     * คืนค่าพลังโจมตีพื้นฐานของตัวละคร (ไม่รวมโบนัสจากเครื่องประดับ)
     *
     * @requires -
     * @return ค่า {@code this.Atk}
     */
    double getAtk() {
        return Atk;
    }

    /**
     * คืนค่าพลังป้องกันพื้นฐานของตัวละคร (ไม่รวมโบนัสจากเครื่องประดับ)
     *
     * @requires -
     * @return ค่า {@code this.Def}
     */
    double getDef() {
        return Def;
    }

    /**
     * คืนค่าความเร็วพื้นฐานของตัวละคร (ไม่รวมโบนัสจากเครื่องประดับ)
     *
     * @requires -
     * @return ค่า {@code this.Speed}
     */
    double getSpeed() {
        return Speed;
    }

    /**
     * กำหนดค่าพลังชีวิตสูงสุดพื้นฐานและตั้งค่าพลังชีวิตปัจจุบันให้เต็ม
     *
     * @param maxHp ค่าพลังชีวิตสูงสุดใหม่
     * @requires {@code maxHp > 0}
     * @effects ตั้งค่า {@code this.maxHp = maxHp} และ {@code this.HP = maxHp}
     */
    void setMaxHp(double maxHp) {
        this.maxHp = maxHp;
        this.HP = maxHp;
    }

    /**
     * กำหนดค่ามานาสูงสุดพื้นฐานและตั้งค่ามานาปัจจุบันให้เต็ม
     *
     * @param maxMana ค่ามานาสูงสุดใหม่
     * @requires {@code maxMana >= 0}
     * @effects ตั้งค่า {@code this.maxMana = maxMana} และ {@code this.Mana = maxMana}
     */
    void setMaxMana(double maxMana) {
        this.maxMana = maxMana;
        this.Mana = maxMana;
    }

    /**
     * กำหนดค่าพลังโจมตีพื้นฐานของตัวละคร
     *
     * @param Atk ค่าพลังโจมตีใหม่
     * @requires {@code Atk >= 0}
     * @effects ตั้งค่า {@code this.Atk = Atk}
     */
    void setAtk(double Atk) {
        this.Atk = Atk;
    }

    /**
     * กำหนดค่าพลังป้องกันพื้นฐานของตัวละคร
     *
     * @param Def ค่าพลังป้องกันใหม่
     * @requires {@code Def >= 0}
     * @effects ตั้งค่า {@code this.Def = Def}
     */
    void setDef(double Def) {
        this.Def = Def;
    }

    /**
     * กำหนดค่าความเร็วพื้นฐานของตัวละคร
     *
     * @param Speed ค่าความเร็วใหม่
     * @requires {@code Speed >= 0}
     * @effects ตั้งค่า {@code this.Speed = Speed}
     */
    void setSpeed(double Speed) {
        this.Speed = Speed;
    }

    /**
     * สร้างตัวละครใหม่ด้วยชื่อที่ระบุและตั้งค่าเลเวลเริ่มต้นเป็น 1
     *
     * @param name ชื่อของตัวละคร
     * @requires {@code name != null && !name.isBlank()}
     * @effects กำหนด {@code this.name = name} และ {@code this.Level = 1}
     */
    public Character(String name) {
        this.name = name;
        this.Level = 1;
    }

    /**
     * กำหนดอาชีพใหม่ให้กับตัวละครและอัปเดตค่าสถานะพื้นฐานรวมถึงรายการสกิลตามอาชีพนั้น
     *
     * @param newJob อาชีพใหม่ที่ต้องการกำหนดให้ตัวละคร
     * @requires {@code newJob != null} (หากเป็น {@code null} จะไม่มีการเปลี่ยนแปลงค่าสถานะหรือสกิล)
     * @effects ปรับปรุง {@code this.currentJob} เป็น {@code newJob},
     *          รีเซ็ตค่าสถานะพื้นฐาน ({@code maxHp}, {@code maxMana}, {@code Atk}, {@code Def}, {@code Speed})
     *          รวมถึง {@code HP} และ {@code Mana} ตามที่ {@code newJob.setStats(this)} กำหนด
     *          และแทนที่ {@code this.skillList} ด้วยรายการสกิลจาก {@code newJob.setSkills()}
     */
    void setCurrentJob(Jobs newJob) {
        this.currentJob = newJob;
        if (this.currentJob != null) {
            this.currentJob.setStats(this);
            this.skillList = this.currentJob.setSkills();
        }
    }

    /**
     * สวมใส่เครื่องประดับชิ้นใหม่ให้กับตัวละคร โดยป้องกันการใส่ประเภทซ้ำ (Ring, Boots, Rune)
     *
     * @param newAcc เครื่องประดับที่ต้องการสวมใส่
     * @requires {@code newAcc != null} และตัวละครยังไม่มีเครื่องประดับประเภทเดียวกับ {@code newAcc} ใน {@code this.Acc}
     * @effects หากตรงเงื่อนไข จะเพิ่ม {@code newAcc} เข้าไปยัง {@code this.Acc} และแสดงข้อความยืนยันทางหน้าจอ;
     *          มิฉะนั้นจะไม่เปลี่ยนแปลง {@code this.Acc}
     */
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

    /**
     * ถอดเครื่องประดับที่ระบุออกจากตัวละคร
     *
     * @param currAcc เครื่องประดับที่ต้องการถอด
     * @requires {@code currAcc != null}
     * @effects หากพบ {@code currAcc} ใน {@code this.Acc} จะลบออกและแสดงข้อความยืนยันทางหน้าจอ
     */
    void unequipAccessory(Accessory currAcc) {
        if (Acc.remove(currAcc)) {
            IO.println(name + " unequip " + currAcc.getName());
        }
    }

    /**
     * คำนวณพลังโจมตีรวมของตัวละครจากค่าพื้นฐานบวกโบนัสของเครื่องประดับทั้งหมดที่สวมใส่
     *
     * @requires สมาชิกใน {@code this.Acc} ไม่เป็น {@code null}
     * @return ผลรวมของ {@code this.Atk} กับ {@code item.getBonusAtk()} ของทุกชิ้นใน {@code this.Acc}
     */
    double getTotalAtk() {
        double total = this.Atk;
        for (Accessory item : Acc) {
            total += item.getBonusAtk();
        }
        return total;
    }

    /**
     * คำนวณพลังป้องกันรวมของตัวละครจากค่าพื้นฐานบวกโบนัสของเครื่องประดับทั้งหมดที่สวมใส่
     *
     * @requires สมาชิกใน {@code this.Acc} ไม่เป็น {@code null}
     * @return ผลรวมของ {@code this.Def} กับ {@code item.getBonusDef()} ของทุกชิ้นใน {@code this.Acc}
     */
    double getTotalDef() {
        double total = this.Def;
        for (Accessory item : Acc) {
            total += item.getBonusDef();
        }
        return total;
    }

    /**
     * คำนวณความเร็วรวมของตัวละครจากค่าพื้นฐานบวกโบนัสของเครื่องประดับทั้งหมดที่สวมใส่
     *
     * @requires สมาชิกใน {@code this.Acc} ไม่เป็น {@code null}
     * @return ผลรวมของ {@code this.Speed} กับ {@code item.getBonusSpeed()} ของทุกชิ้นใน {@code this.Acc}
     */
    double getTotalSpeed() {
        double total = this.Speed;
        for (Accessory item : Acc) {
            total += item.getBonusSpeed();
        }
        return total;
    }

    /**
     * คำนวณมานาสูงสุดรวมของตัวละครจากค่าพื้นฐานบวกโบนัสของเครื่องประดับทั้งหมดที่สวมใส่
     *
     * @requires สมาชิกใน {@code this.Acc} ไม่เป็น {@code null}
     * @return ผลรวมของ {@code this.maxMana} กับ {@code item.getBonusMana()} ของทุกชิ้นใน {@code this.Acc}
     */
    double getTotalMaxMana() {
        double total = this.maxMana;
        for (Accessory item : Acc) {
            total += item.getBonusMana();
        }
        return total;
    }

    /**
     * เพิ่มมอนสเตอร์หนึ่งตัวเข้าไปใน {@code this.monsterList}
     *
     * @param monster มอนสเตอร์ที่ตัวละครพบ
     * @requires {@code monster != null}
     * @effects เพิ่ม {@code monster} ต่อท้ายลงใน {@code this.monsterList} และแสดงข้อความแจ้งเตือนทางหน้าจอ
     */
    void encounterMonster(Monster monster) { // single
        if (monster != null) {
            monsterList.add(monster);
            IO.println(name + " encountered " + monster.getName()
                    + " (HP: " + monster.getHp() + ")");
        }
    }

    /**
     * เพิ่มรายการมอนสเตอร์ที่พบทั้งหมดเข้าไปใน {@code this.monsterList}
     *
     * @param monsters รายการมอนสเตอร์ที่เป็น subtype ของ {@code Monster}
     * @requires {@code monsters != null} และสมาชิกภายในไม่เป็น {@code null}
     * @effects เพิ่มสมาชิกทุกตัวจาก {@code monsters} ต่อท้ายลงใน {@code this.monsterList}
     */
    void encounterMonsters(List<? extends Monster> monsters) { // multi
        if (monsters != null) {
            monsterList.addAll(monsters);
        }
    }

    /**
     * ค้นหาเครื่องประดับประเภท {@code Rune} ที่ตัวละครสวมใส่อยู่ในปัจจุบัน
     *
     * @requires -
     * @return ออบเจกต์ {@code Rune} ที่สวมใส่อยู่ หรือ {@code null} หากไม่ได้สวมใส่ {@code Rune}
     */
    private Rune findEquippedRune() {
        for (Accessory item : Acc) {
            if (item instanceof Rune r) {
                return r;
            }
        }
        return null;
    }

    /**
     * รับรางวัล (Coin, Gem, EXP และ Rune หายากหากมี) จากมอนสเตอร์ที่ถูกกำจัดแล้ว
     * หากดรอป Rune และตัวละครสวมใส่ Rune อยู่แล้ว จะรับอินพุต (y/n) เพื่อตัดสินใจเปลี่ยนของ
     *
     * @param defeated มอนสเตอร์ที่ต้องการรับรางวัล
     * @requires {@code defeated != null && defeated.isDead()}
     * @effects เพิ่ม {@code this.Coin} ตาม {@code defeated.dropCoins()},
     *          เพิ่ม {@code this.Gem} ตาม {@code defeated.dropGems()},
     *          เรียก {@code gainExp(defeated.dropExp())} เพื่อเพิ่ม EXP และตรวจสอบการอัปเลเวล,
     *          และหาก {@code defeated.dropRune() != null} อาจเปลี่ยนแปลงรายการ Rune ใน {@code this.Acc}
     *          ขึ้นอยู่กับสถานะปัจจุบันและการตัดสินใจของผู้ใช้
     */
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

    /**
     * เพิ่มค่าประสบการณ์ (EXP) ให้ตัวละคร และทำการอัปเลเวลซ้ำๆ จนกว่า EXP ที่เหลือจะน้อยกว่าเกณฑ์ของเลเวลปัจจุบัน
     *
     * @param amount จำนวน EXP ที่ต้องการเพิ่ม
     * @requires {@code amount > 0}
     * @effects เพิ่ม {@code this.Exp} ขึ้น {@code amount};
     *          สำหรับทุกรอบที่ {@code this.Exp >= this.Level * 100.0} จะหัก EXP ตามเกณฑ์,
     *          เพิ่ม {@code this.Level} ขึ้น 1, เพิ่มค่าสถานะ ({@code maxHp +20}, {@code maxMana +10},
     *          {@code Atk +5}, {@code Def +3}), และฟื้นฟู {@code HP} กับ {@code Mana} ให้เต็ม
     */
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

    /**
     * ตรวจสอบว่าตัวละครตายแล้วหรือไม่
     *
     * @requires -
     * @return {@code true} หาก {@code this.HP <= 0}, มิฉะนั้นคืนค่า {@code false}
     */
    public boolean isDead() {
        return this.HP <= 0;
    }

    /**
     * หักพลังชีวิตของตัวละครจากความเสียหายที่ได้รับ หลังหักลบค่าพลังป้องกันรวม ({@code getTotalDef()})
     *
     * @param rawDamage ค่าความเสียหายดิบก่อนหักลบพลังป้องกัน
     * @requires {@code rawDamage >= 0}
     * @effects ลดค่า {@code this.HP} ลงเท่ากับ {@code max(1.0, rawDamage - getTotalDef())}
     *          โดยไม่ให้ {@code this.HP} ต่ำกว่า {@code 0.0} และแสดงข้อความความเสียหายทางหน้าจอ
     */
    public void takeDamage(double rawDamage) {
        double finalDamage = Math.max(1.0, rawDamage - getTotalDef());
        this.HP = Math.max(0.0, this.HP - finalDamage);
        IO.println(this.name + " took " + finalDamage + " dmg! (HP: " + this.HP + "/" + this.maxHp + ")");
    }

    /**
     * ฟื้นคืนชีพตัวละครที่ตายแล้วโดยหักเหรียญตามสูตร {@code respawnCost * this.Level}
     *
     * @requires ตัวละครอยู่ในสถานะตาย ({@code this.HP <= 0}) และมีเหรียญเพียงพอ ({@code this.Coin >= respawnCost * this.Level})
     * @effects หากฟื้นคืนชีพสำเร็จ จะหัก {@code this.Coin} ลงเท่ากับ {@code respawnCost * this.Level},
     *          ตั้งค่า {@code this.HP = this.maxHp} และ {@code this.Mana = getTotalMaxMana()};
     *          มิฉะนั้นจะไม่เปลี่ยนแปลงสถานะของตัวละคร
     * @return {@code true} หากฟื้นคืนชีพสำเร็จ, {@code false} หากตัวละครยังไม่ตายหรือมีเหรียญไม่เพียงพอ
     */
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

    /**
     * ดำเนินการต่อสู้แบบผลัดกันโจมตีระหว่างตัวละครกับมอนสเตอร์จนกว่าฝ่ายใดฝ่ายหนึ่งจะตาย
     *
     * @param monster มอนสเตอร์คู่ต่อสู้
     * @requires {@code monster != null && !monster.isDead()}
     * @effects หากตัวละครตายอยู่จะพยายามเรียก {@code respawn()} ก่อนเริ่มสู้ (หากล้มเหลวจะยกเลิก);
     *          เพิ่ม {@code monster} เข้า {@code this.monsterList} หากยังไม่มี;
     *          ผลัดกันลด {@code HP} ของทั้งสองฝ่ายจนฝ่ายใดฝ่ายหนึ่งตาย;
     *          หาก {@code monster} ตาย จะเรียก {@code claimRewards(monster)} และลบออกจาก {@code this.monsterList};
     *          หากตัวละครตาย จะพยายามเรียก {@code respawn()} แล้วจบการต่อสู้ทันที
     */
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
    /**
     * กำหนดค่าสถานะพื้นฐานให้กับตัวละครตามอาชีพ
     *
     * @param character ตัวละครที่ต้องการกำหนดค่าสถานะ
     * @requires {@code character != null}
     * @effects แก้ไขค่าสถานะพื้นฐาน ({@code maxHp}, {@code maxMana}, {@code Atk}, {@code Def}, {@code Speed})
     *          ของ {@code character} รวมถึงฟื้นฟู {@code HP} และ {@code Mana} ให้เต็ม
     */
    void setStats(Character character);

    /**
     * สร้างและคืนค่ารายการสกิลเริ่มต้นประจำอาชีพ
     *
     * @requires -
     * @effects ไม่เปลี่ยนแปลงสถานะของออบเจกต์อาชีพ
     * @return {@code List<Skill>} ใหม่ที่บรรจุสกิลเริ่มต้นของอาชีพนั้น
     */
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

    /**
     * คืนค่าชื่อของสกิล
     *
     * @requires -
     * @return ค่า {@code this.skillName}
     */
    String getSkillName() {
        return skillName;
    }

    /**
     * สร้างสกิลใหม่
     *
     * @param skillName ชื่อของสกิล
     * @param type ประเภทของสกิล ({@code DAMAGE}, {@code HEAL}, {@code SHIELD})
     * @param power ความแรงหรือผลของสกิล
     * @param cost มานาที่ต้องใช้ในการร่ายสกิล
     * @requires {@code skillName != null && type != null && power >= 0 && cost >= 0}
     * @effects กำหนดค่าเริ่มต้นให้กับฟิลด์ {@code skillName}, {@code type}, {@code power}, และ {@code cost}
     */
    public Skill(String skillName, SkillType type, double power, double cost){ // construct a SKILL
        this.skillName = skillName;
        this.type = type;
        this.power = power;
        this.cost = cost;
    }

    /**
     * ใช้งานสกิลโดยผู้ร่าย ({@code caster}) ตามประเภทของสกิล ({@code DAMAGE}, {@code HEAL}, {@code SHIELD})
     *
     * @param caster ตัวละครที่เป็นผู้ใช้สกิล
     * @param targetIndex ตำแหน่ง (index) ของมอนสเตอร์เป้าหมายใน {@code caster.monsterList} (ใช้เฉพาะกรณี {@code DAMAGE})
     * @requires {@code caster != null}, ตัวละครยังมีชีวิต ({@code !caster.isDead()}),
     *           และมีมานาเพียงพอ ({@code caster.Mana >= this.cost});
     *           สำหรับสกิลประเภท {@code DAMAGE} ต้องมี {@code 0 <= targetIndex < caster.monsterList.size()}
     * @effects ลด {@code caster.Mana} ลงเท่ากับ {@code this.cost};
     *          - กรณี {@code DAMAGE}: สร้างความเสียหาย {@code caster.getTotalAtk() + this.power} ให้เป้าหมายที่ {@code targetIndex}
     *            และหากเป้าหมายตายจะเรียก {@code caster.claimRewards(target)} แล้วลบออกจาก {@code caster.monsterList}
     *          - กรณี {@code HEAL}: เพิ่ม {@code caster.HP} ขึ้น {@code this.power} โดยไม่เกิน {@code caster.maxHp}
     *          - กรณี {@code SHIELD}: เพิ่ม {@code caster.Def} ขึ้น {@code this.power}
     *          (หาก {@code caster.isDead()} จะพยายามเรียก {@code caster.respawn()} และไม่ร่ายสกิลในรอบนี้)
     */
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

    /**
     * คืนค่าชื่อระดับวัสดุ
     *
     * @requires -
     * @return ค่า {@code this.label}
     */
    public String getLabel() {
        return label;
    }

    /**
     * คืนค่าตัวคูณความแรงตามระดับวัสดุ
     *
     * @requires -
     * @return ค่า {@code this.multiplier}
     */
    public double getMultiplier() {
        return multiplier;
    }
}

interface Accessory{
    /**
     * คืนค่าชื่อเครื่องประดับพร้อมระดับการตีบวก โดยเริ่มที่ 1
     * @requires -
     * @return ชื่อเครื่องประดับในรูปแบบ {@code "<Tier> <Type> +<level>"}
     */
    String getName();

    /**
     * คืนค่าโบนัสพลังโจมตีจากเครื่องประดับ
     * @requires -
     * @return ค่าโบนัสพลังโจมตี (เป็น {@code 0} หากเครื่องประดับประเภทนี้ไม่เพิ่ม ATK)
     */
    double getBonusAtk();

    /**
     * คืนค่าโบนัสพลังป้องกันจากเครื่องประดับ
     * @requires -
     * @return ค่าโบนัสพลังป้องกัน (เป็น {@code 0} หากเครื่องประดับประเภทนี้ไม่เพิ่ม DEF)
     */
    double getBonusDef();

    /**
     * คืนค่าโบนัสความเร็วจากเครื่องประดับ
     * @requires -
     * @return ค่าโบนัสความเร็ว (เป็น {@code 0} หากเครื่องประดับประเภทนี้ไม่เพิ่ม Speed)
     */
    double getBonusSpeed();

    /**
     * คืนค่าโบนัสมานาสูงสุดจากเครื่องประดับ
     * @requires -
     * @return ค่าโบนัสมานาสูงสุด (เป็น {@code 0} หากเครื่องประดับประเภทนี้ไม่เพิ่ม Mana)
     */
    double getBonusMana();

    /**
     * คืนค่าระดับการตีบวกปัจจุบันของเครื่องประดับ
     * @requires -
     * @return ค่า {@code level} ปัจจุบัน (1–5)
     */
    int getLevel();

    /**
     * ตีบวกเครื่องประดับโดยใช้เหรียญและอัญมณีของตัวละคร
     *
     * @param character ตัวละครผู้จ่ายวัตถุดิบในการตีบวก
     * @requires {@code character != null}, {@code this.getLevel() < 5},
     *           และ {@code character} มี {@code Coin} และ {@code Gem} เพียงพอ
     * @effects หากตรงเงื่อนไข จะหัก {@code Coin} และ {@code Gem} ของ {@code character};
     *          สุ่มโอกาสสำเร็จตาม {@code getSuccessRate()} หากสำเร็จจะเพิ่ม {@code level} ขึ้น 1
     */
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

    /**
     * คำนวณเปอร์เซ็นต์โอกาสสำเร็จในการตีบวกเครื่องประดับครั้งถัดไปตามระดับเลเวลและวัสดุ
     *
     * @requires -
     * @return อัตราความสำเร็จเป็นเปอร์เซ็นต์ (ไม่ต่ำกว่า {@code 15.0})
     */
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

    /**
     * คำนวณเปอร์เซ็นต์โอกาสสำเร็จในการตีบวกเครื่องประดับครั้งถัดไปตามระดับเลเวลและระดับวัสดุ
     *
     * @requires -
     * @return อัตราความสำเร็จเป็นเปอร์เซ็นต์ (ไม่ต่ำกว่า {@code 15.0})
     */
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

    /**
     * คำนวณเปอร์เซ็นต์โอกาสสำเร็จในการตีบวกเครื่องประดับครั้งถัดไปตามระดับเลเวลและวัสดุ
     *
     * @requires -
     * @return อัตราความสำเร็จเป็นเปอร์เซ็นต์ (ไม่ต่ำกว่า {@code 15.0})
     */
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

    /**
     * คืนค่าชื่อมอนสเตอร์พร้อมระดับเลเวล
     * @requires -
     * @return ชื่อมอนสเตอร์ในรูปแบบ {@code "<name> (Lv.<level>)"}
     */
    String getName();

    /**
     * คืนค่าพลังชีวิตปัจจุบันของมอนสเตอร์
     * @requires -
     * @return ค่า {@code hp} ปัจจุบัน
     */
    double getHp();

    /**
     * คืนค่าพลังโจมตีของมอนสเตอร์
     * @requires -
     * @return ค่า {@code atk}
     */
    double getAtk();

    /**
     * คืนค่าพลังป้องกันของมอนสเตอร์
     * @requires -
     * @return ค่า {@code def}
     */
    double getDef();

    /**
     * คืนค่าระดับเลเวลของมอนสเตอร์
     * @requires -
     * @return ค่า {@code level}
     */
    int getLevel();

    /**
     * หักพลังชีวิตของมอนสเตอร์จากความเสียหายที่ได้รับหลังหักลบพลังป้องกัน
     *
     * @param rawDamage ค่าความเสียหายดิบก่อนหักลบพลังป้องกัน
     * @requires {@code rawDamage >= 0}
     * @effects ลดค่า {@code hp} ลงเท่ากับ {@code max(1.0, rawDamage - def)} โดยไม่ให้ต่ำกว่า {@code 0.0}
     *          และแสดงข้อความความเสียหายทางหน้าจอ
     */
    void takeDamage(double rawDamage);

    /**
     * ตรวจสอบว่ามอนสเตอร์ตายแล้วหรือไม่
     * @requires -
     * @return {@code true} หาก {@code hp <= 0}, มิฉะนั้นคืนค่า {@code false}
     */
    boolean isDead();

    /**
     * คืนค่าจำนวนเหรียญที่มอนสเตอร์ดรอปเมื่อถูกกำจัด
     * @requires -
     * @return จำนวนเหรียญ ({@code Coin})
     */
    double dropCoins();

    /**
     * คืนค่าจำนวนอัญมณีที่มอนสเตอร์ดรอปเมื่อถูกกำจัด
     * @requires -
     * @effects ไม่เปลี่ยนแปลงสถานะภายใน
     * @return จำนวนอัญมณี ({@code Gem})
     */
    double dropGems();

    /**
     * คืนค่าประสบการณ์ที่มอนสเตอร์ดรอปเมื่อถูกกำจัด
     * @requires -
     * @return จำนวนประสบการณ์ ({@code EXP})
     */
    double dropExp();

    /**
     * สุ่มดรอปรูนหายากเมื่อมอนสเตอร์ถูกกำจัด (มอนสเตอร์ทั่วไปไม่ดรอปรูน)
     * @requires -
     * @return {@code Rune} ที่ดรอป หรือ {@code null} หากไม่ดรอป
     */
    default Rune dropRune() {
        return null;
    }
}

    class Slime implements Monster {
        private final String name;
        private double hp;
        private final double maxHp;
        private final double atk;
        private final double def;
        private final int level;

        /**
         * สร้างมอนสเตอร์ {@code Slime} ใหม่ โดยปรับค่าสถานะตามระดับเลเวล
         * (ใช้ชื่อเริ่มต้นเป็น {@code "Slime"})
         *
         * @param baseHp ค่าพลังชีวิตฐานก่อนคูณสเกลเลเวล
         * @param baseAtk ค่าพลังโจมตีฐานก่อนคูณสเกลเลเวล
         * @param baseDef ค่าพลังป้องกันฐานก่อนคูณสเกลเลเวล
         * @param level ระดับเลเวลของมอนสเตอร์ (หากน้อยกว่า 1 จะถูกปรับเป็น 1)
         * @requires {@code baseHp > 0 && baseAtk >= 0 && baseDef >= 0}
         * @effects เรียก {@code this("Slime", baseHp, baseAtk, baseDef, level)} เพื่อกำหนดค่าเริ่มต้น
         */
        public Slime(double baseHp, double baseAtk, double baseDef, int level) {
            this("Slime", baseHp, baseAtk, baseDef, level);
        }

        /**
         * สร้างมอนสเตอร์ในตระกูลสไลม์พร้อมกำหนดชื่อเองและปรับค่าสถานะตามสเกลเลเวล
         * (สำหรับให้คลาส KingSlime เรียกใช้เพื่อป้องกันการคูณสเกลเลเวลซ้ำซ้อน)
         *
         * @param name ชื่อของมอนสเตอร์
         * @param baseHp ค่าพลังชีวิตฐานก่อนคูณสเกลเลเวล
         * @param baseAtk ค่าพลังโจมตีฐานก่อนคูณสเกลเลเวล
         * @param baseDef ค่าพลังป้องกันฐานก่อนคูณสเกลเลเวล
         * @param level ระดับเลเวลของมอนสเตอร์ (หากน้อยกว่า 1 จะถูกปรับเป็น 1)
         * @requires {@code name != null && !name.isBlank() && baseHp > 0 && baseAtk >= 0 && baseDef >= 0}
         * @effects กำหนด {@code this.name = name}, {@code this.level = max(1, level)},
         *          คำนวณ {@code scale = 1.0 + (this.level - 1) * 0.25},
         *          และตั้งค่า {@code maxHp}, {@code hp}, {@code atk}, {@code def} ตามค่าฐานคูณด้วย {@code scale}
         */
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

        /**
         * สร้างบอส {@code KingSlime} ใหม่ โดยใช้ชื่อ {@code "King Slime"}
         * และส่งค่าฐานไปยัง {@code Slime} เพื่อปรับสเกลเลเวลเพียงครั้งเดียว
         *
         * @param baseHp ค่าพลังชีวิตฐานก่อนคูณสเกลเลเวล
         * @param baseAtk ค่าพลังโจมตีฐานก่อนคูณสเกลเลเวล
         * @param baseDef ค่าพลังป้องกันฐานก่อนคูณสเกลเลเวล
         * @param level ระดับเลเวลของบอส (หากน้อยกว่า 1 จะถูกปรับเป็น 1)
         * @requires {@code baseHp > 0 && baseAtk >= 0 && baseDef >= 0}
         * @effects เรียก {@code super("King Slime", baseHp, baseAtk, baseDef, level)} เพื่อกำหนดค่าเริ่มต้น
         */
        public KingSlime(double baseHp, double baseAtk, double baseDef, int level) {
            super("King Slime", baseHp, baseAtk, baseDef, level);
        }

        /**
         * แยกร่างเพื่อสร้างลูกน้อง {@code Slime} จำนวน {@code MinionCount} (4 ตัว) โดยทำงานได้เพียงครั้งเดียวต่อตัว
         *
         * @requires {@code !isDead() && !this.hasDuplicated}
         * @effects หากตรงเงื่อนไข จะตั้งค่า {@code this.hasDuplicated = true} และแสดงข้อความแจ้งเตือนการแยกร่าง
         * @return {@code List<Slime>} ที่บรรจุลูกน้อง {@code Slime} จำนวน 4 ตัว (เลเวล {@code max(1, getLevel() - 1)})
         *         หากแยกร่างสำเร็จ; หรือคืนค่า {@code List.of()} (ลิสต์ว่างแบบแก้ไขไม่ได้) หากตายแล้วหรือเคยแยกร่างไปแล้ว
         */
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

        /**
         * สุ่มดรอปรูนหายากเมื่อ {@code KingSlime} ถูกกำจัดแล้ว
         *
         * @requires {@code isDead()} (บอสต้องตายแล้วจึงจะสุ่มดรอปได้)
         * @effects ไม่เปลี่ยนแปลงสถานะภายในของ {@code KingSlime}
         * @return {@code Rune.diamondRune()} (โอกาส 10%), {@code Rune.goldRune()} (โอกาส 30%),
         *         หรือ {@code null} (โอกาส 60% รวมถึงกรณีที่เรียกใช้ขณะ {@code !isDead()})
         */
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


