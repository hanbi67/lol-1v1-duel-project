public class Charactor {

    private int hp;

    public void Character(int hp) {
        this.hp = hp;
    }

    public void setHp(int hp) {
        if(hp <= 0){
            throw new IllegalArgumentException("");
        }
        if(this.hp > hp){
            throw new IllegalArgumentException("");
        }

        this.hp = hp;
    }

    // 내부 규칙 검사 (외부에 노출하지 않음)
    private void checkAlive(){
        if(hp <= 0){
            throw new IllegalStateException("캐릭터가 이미 사망했습니다.");
        }
    }

    //실제 공격 로직
    public void attackInternal(){
        checkAlive();
        System.out.println("공격을 수행합니다.");
    }

}
