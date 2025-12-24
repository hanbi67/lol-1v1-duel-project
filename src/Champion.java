public abstract class Champion {
    //공통 필드
    private String name;
    private int level;
    private int hp;
    private int mp;
    private int attackDamage;
    private int crit_Damage;
    private int defense;
    private int resurrectCount;

    //Champion 생성 시 createdCount 증가
    private static int createdCount = 0;

    //챔피언 생성할 때 name을 제외한 나머지 값은 GameConstants, ChampionStat 에서 불러옴.
    public Champion(String name) {
        this.name = name;
        this.level = GameConstants.BASE_LEVEL;
        this.hp = ChampionStat.HP.getBaseValue();
        this.mp = ChampionStat.MP.getBaseValue();
        this.attackDamage = ChampionStat.ATTACK_DAMAGE.getBaseValue() + crit_Damage;
        //치명타 확률
        this.crit_Damage = (int) (GameConstants.CRIT_CHANCE * Math.random() * 10);
        this.defense = ChampionStat.DEFENSE.getBaseValue();
        this.resurrectCount = GameConstants.BASE_RESURRECT_COUNT;

        createdCount++;
    }
    //기본 공격
    public void basicAttack(Champion target){
        System.out.println(getName() + " → " + target.getName() + " 평타 공격!");
        int finalDamage = this.attackDamage;
        target.takeDamage(finalDamage);
    }

    //공격 받았을 때
    public void takeDamage(int damage){
        //받은 공격력 - 나의 방어력 = 실제 데미지 
        int actualDamage = damage - this.defense;
        if(actualDamage < 0){
            actualDamage = 0;
        }
        
        this.hp -= actualDamage;

        System.out.println(this.name + "이(가)" + actualDamage + " 피해를 받았습니다!");
        System.out.println("현재 체력: " + this.hp);

        //체력이 0 이하가 되면 캐릭터 사망 메세지 출력
        if(hp <= 0){
            System.out.println(name + " 사망!");
        }
    }

    //레벨업
    public void levelUp(){
        //레벨업 제한
        if(this.level >= GameConstants.MAX_LEVEL){
            System.out.println("이미 최고 레벨입니다!");
        }

        this.level++;
        this.hp += 50;
        this.mp += 30;
        this.attackDamage += 10;
        this.defense += 5;
        System.out.println(name + " 레벨업! 현재 레벨: "+ level);
    }

    //마나 부족 메세지용
//    public void manaInsufficient(){
//        System.out.println(name + " 마나 부족!");
//    }

    //마나 소모(부족 시 예외)
    public void consumeMp(int mpCost){
        if(mpCost < 0){
            throw new IllegalArgumentException("마나는 항상 0 이상부터 소모됩니다.");
        }
        //내가 가진 mp보다 소모될 양이 더 많을 경우
        if (this.mp < mpCost){
            System.out.println(name + " 마나 부족!");
            throw new ManaInsufficientException(getName() + "의 마나가 부족합니다! (필요: " + mpCost + ", 현재: " + this.mp + ")");
        }
        this.mp -= mpCost;
    }

    public void checkAlive(){
        if(hp <= 0){
            throw new DeadChampionActionException(name + "은(는) 이미 사망했습니다!");
        }
    }


    //추상 메서드
    //Q스킬
    public abstract void useQ(Champion target);

    //W스킬
    public abstract void useW(Champion target);

    //E스킬
    public abstract void useE(Champion target);

    //R스킬
    public abstract void useR(Champion target);


    //게터
    public String getName(){
        return this.name;
    }

    public int getHp() {
        return hp;
    }

    public int getMp() {
        return mp;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public int getDefense() {
        return defense;
    }

    public static int getCreatedCount() {
        return createdCount;
    }


    //세터
    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setMp(int mp) {
        if(mp <= 0){
            mp = 0;
        }
        this.mp = mp;
    }

    public void setAttackDamage(int attackDamage){
        this.attackDamage = attackDamage;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public void setResurrectCount() {
        resurrectCount++;
    }
}
