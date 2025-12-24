public class Garen extends Champion{

    //생성자
    public Garen(String name){
        super(name);
    }

    @Override
    public void useQ(Champion target) {
        checkAlive(); //사망 검사
        target.checkAlive(); //상대가 죽었는지도 검사

        System.out.println(getName() + "의 Q 스킬!");
        target.takeDamage(getAttackDamage() + 30);
        consumeMp(15);
    }

    @Override
    public void useW(Champion target) {
        checkAlive(); //사망 검사
        target.checkAlive(); //상대가 죽었는지도 검사

        System.out.println(getName() + "의 W 스킬!");
        setDefense(getDefense()+20);
        target.takeDamage(getAttackDamage() + 40);
        consumeMp(20);
    }

    @Override
    public void useE(Champion target) {
        checkAlive(); //사망 검사
        target.checkAlive(); //상대가 죽었는지도 검사

        System.out.println(getName() + "의 E 스킬!");
        target.takeDamage(getAttackDamage() * 2);
        consumeMp(10);
    }

    @Override
    public void useR(Champion target) {
        checkAlive(); //사망 검사
        target.checkAlive(); //상대가 죽었는지도 검사

        System.out.println(getName() + "의 R 스킬!");
        target.takeDamage(getAttackDamage() + 20);
        consumeMp(15);
    }
}
