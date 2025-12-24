public enum ChampionStat {
    //속성(체력/공격/방어)
    HP(100, 1000),
    MP(50, 999),
    ATTACK_DAMAGE(30, 999),
    DEFENSE(20, 999);

    private final int baseValue;
    private final int maxValue;

    ChampionStat(int baseValue, int maxValue){
        this.baseValue = baseValue;
        this.maxValue = maxValue;
    }

    public int getBaseValue() {
        return baseValue;
    }
    public int getMaxValue() {
        return maxValue;
    }
}
