import java.util.Optional;

public class BattleService {

    public boolean attack(Charactor charactor){
        try {
            charactor.attackInternal();
            return true;
        }catch (IllegalArgumentException e){
            //외부에서는 예외를 삼키고
            // 안정적인 결과로 변환
            return false;
        }
    }

    // ChampionPool에서 이름으로 타겟을 고른다
    public Optional<Champion> findTarget(ChampionPool pool, String name) {
        if (pool == null || name == null) {
            return Optional.empty();
        }
        Champion target = pool.getChampion(name);
        if (target == null) { // <- 핵심 조건불만족
            return Optional.empty();
        }

        return Optional.of(target);
    }

}
