public class DuelMode {

    public void start(){

        //1) 챔피언 Pool 생성
        ChampionPool championPool = new ChampionPool();
        championPool.addChampion(new Garen("가렌"));
        championPool.addChampion(new Ashe("애쉬"));
        championPool.addChampion(new Lux("럭스"));
        championPool.addChampion(new Teemo("티모"));

        //2) 사용자 입력 또는 랜덤 선택으로 2명 선택
        Team<Champion> red = new Team<>("레드");
        Team<Champion> blue = new Team<>("블루");

        //팀 배치
        red.addMember(championPool.getChampion("가렌"));
        red.addMember(championPool.getChampion("애쉬"));

        blue.addMember(championPool.getChampion("럭스"));
        blue.addMember(championPool.getChampion("티모"));

        //3) 안전 전투(SafeBattle) 진행
        //SafeBattle에서 1:1로 결투할 챔피언 '랜덤' 선택
        SafeBattle.duel(red, blue);

        //4) 승패 또는 전투 종료 메시지 출력
        System.out.println("=== 결투 모드 종료 ===");
    }
}
