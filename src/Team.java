import java.util.*;

public class Team <T extends Champion>{
    //팀별 멤버
    private List<T> members = new ArrayList<>();
    private Map<String, T> membersByMap = new HashMap<>(); // 새로 추가

    private String name;

    //생성자
    public Team(String name){
        this.name = name;
    }

    public void addMember(T champion){
        members.add(champion);
        System.out.println(champion.getName() + ": " + name + "팀");
    }

    public void addInMap(T champion) { //새로 추가
        membersByMap.put("가렌",champion);
    }

    //게터
    public List<T> getMembers() {
        return members;
    }

    public int getTotalHp(){
        int totalHp = 0;
        for(Champion champion : members){
            totalHp += champion.getHp();
        }
        return totalHp;
    }

    //누군가가 팀에서 챔피언을 꺼내려고 한다.
    public Optional<Champion> find(String name) {
        return Optional.ofNullable(membersByMap.get(name));
    }
}
