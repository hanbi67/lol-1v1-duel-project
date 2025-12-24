import java.util.List;
import java.util.Random;

public class SafeBattle {
    private static Random random = new Random();

    public static void duel(Team<Champion> red, Team<Champion> blue){

        try {
            Champion c1 = randompick(red.getMembers());
            Champion c2 = randompick(blue.getMembers());

            System.out.println("\n===== 전투 시작 =====");
            System.out.println(c1.getName() + " vs " + c2.getName());

            c1.basicAttack(c2);
            c2.basicAttack(c1);

            try {
                c1.useQ(c2);
            } catch (ManaInsufficientException e) {
                System.out.println("스킬 실패: " + e.getMessage());
            }

            try {
                c2.useQ(c1);
            } catch (ManaInsufficientException e) {
                System.out.println("스킬 실패: " + e.getMessage());
            }

            try {
                c1.useW(c2);
            } catch (ManaInsufficientException e) {
                System.out.println("스킬 실패: " + e.getMessage());
            }

            try {
                c2.useW(c1);
            } catch (ManaInsufficientException e) {
                System.out.println("스킬 실패: " + e.getMessage());
            }

            System.out.println("=== 전투를 종료합니다. ===");
        } catch (DeadChampionActionException e) {
            System.out.println("전투 종료 (예외 발생): " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("전투 시작 불가: " + e.getMessage());
        }
    }

    //랜덤으로 챔피언 고르기
    private static Champion randompick(List<Champion> list){
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("팀에 챔피언이 없습니다.");
        }
        return list.get(random.nextInt(list.size()));
    }
}
