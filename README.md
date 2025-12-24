# LOL 1:1 결투 모드 – 통합 프로젝트 완성

객체지향(OOP) + 컬렉션 + 예외 처리(안전 전투)를 통합해서 만든 **콘솔 기반 1:1 결투 모드** 프로젝트입니다.  
팀에 챔피언을 배치한 뒤, 실제 1:1 결투에 참여할 챔피언은 **SafeBattle에서 팀별로 랜덤 1명씩 선택**합니다.

---

## 1. 프로젝트 목표

- 객체지향 OOP 설계를 실전처럼 통합하여 구현
- 클래스/상속/추상화/다형성의 실사용 경험
- static, final, 상수 설계 활용
- 컬렉션과 제네릭 기반의 챔피언 관리
- Optional & 예외를 사용한 “안전한 전투 로직” 구현

---

## 2. 실행 방법

- 실행 클래스: `Main`
- 흐름: `Main` → `DuelMode.start()` → `SafeBattle.duel(...)`
<br/><br/>
---

## 3. 프로그램 진행 흐름

1. **ChampionPool 생성**
   - `ChampionPool(Map)`에 챔피언을 등록합니다.
<br/><br/>
2. **챔피언 선택/배치 (팀당 2명)**
    - `DuelMode`에서 레드/블루 팀을 만들고 각 팀에 챔피언을 배치합니다.
<br/><br/>
3. **안전 전투(SafeBattle) 진행**
    - `SafeBattle`에서 **각 팀 멤버 중 랜덤 1명씩 선택**하여 1:1 결투를 시작합니다.
    - 전투 중 예외 상황(사망 후 행동, 마나 부족)을 예외로 처리합니다.
<br/><br/>   
4. **전투 종료 메시지 출력**
   - 전투 진행 로그 및 종료 메시지를 콘솔에 출력합니다.
<br/><br/>
---

## 4. 필수 구현

### Champion 추상 클래스 기반 OOP 설계
- 공통 필드: `name`, `level`, `hp`, `mp`, `attackDamage`, `defense` 등
- 공통 기능: 기본 공격/피해 처리/레벨업
- 스킬은 추상 메서드로 정의

### 챔피언 2명 이상 구현
- 구현 챔피언: `Garen`, `Ashe`, `Lux`, `Teemo` (4명)
- 각 챔피언별로 스킬 내용이 다르게 구현(Q/W/E/R)

### ChampionPool (Map 기반 관리)
- 이름으로 챔피언을 조회/가져올 수 있도록 구현
- 전체 목록을 반환하는 메서드도 제공하여 확장 가능

### static / final 활용
- Champion 생성 시 createdCount 증가
- GameConstants 클래스에 상수들을 정의해 게임 규칙 관리

### SafeBattle (안전 전투 모듈)
- 팀에서 랜덤으로 1명씩 뽑아 전투 수행
- 사망 상태에서 행동 시 `DeadChampionActionException` 처리
- 스킬 사용 중 마나 부족 시 `ManaInsufficientException` 처리
<br/>(전투 중단 없이 “스킬 실패” 출력)

<br/>

---

## 5. 선택 구현
### ✅ **마나(Mana) 시스템 + 마나 부족 예외 처리**
- `Champion.consumeMp(mpCost)`에서 마나 체크 후 부족하면 예외 발생

### ✅ **Q/W/E/R 스킬 구현**
- 챔피언별로 스킬 효과와 마나 소모가 다르게 동작

### ✅ **Enum 기반 스탯 설계**
- `ChampionStat` enum으로 기본 스탯 값 구조화
<br/><br/><br/>