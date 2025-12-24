public class GameConstants {
    //모든 필드는 public static final
    //속성(체력/공격/방어) -> enum으로 표현
    //게임 설정 상수는 상수 클래스 그대로 유지
    public static final int BASE_LEVEL = 1;
    public static final int MAX_LEVEL = 100;
    public static final int BASE_RESURRECT_COUNT = 0;
    public static final int BASE_CDR = 10;
    public static final String GAME_MODE = "NORMAL";
    public static final double CRIT_CHANCE = 0.2;

    private GameConstants(){} // 인스턴스 생성 방지

}
