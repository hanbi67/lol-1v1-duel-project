public class Lux extends Champion{

    public Lux(String name) {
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
        target.takeDamage(getAttackDamage() + 10);
        consumeMp(15);
    }
}
