import java.util.*;

public class ChampionPool {

    private Map<String, Champion> pool = new HashMap<>();

    public void addChampion(Champion champion) {
        pool.put(champion.getName(), champion);
    }

    public Champion getChampion(String name) {
        return pool.get(name);
    }
    //전체 목록 반환
    public List<Champion> getAllChampions(){
        return new ArrayList<>(pool.values());
    }
}
