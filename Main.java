package hw.ch17;

public class Main {
    public static void main(String[] args) {
        // 학번과 이름 출력
        System.out.println("학번: 20240904, 이름: 최수아");

        // EvenNumberGenerator(0, 30) 생성 (0, 2, 4, ..., 28 생성)
        NumberGenerator generator = new EvenNumberGenerator(0, 30);

        // 3개의 관찰자 객체 생성
        Observer observer1 = new DigitObserver();
        Observer observer2 = new GraphObserver();
        Observer observer3 = new RangeObserver(); // 새롭게 추가된 Observer

        // 관찰자 등록
        generator.addObserver(observer1);
        generator.addObserver(observer2);
        generator.addObserver(observer3);

        // 숫자 생성 및 관찰자 통지 실행
        generator.execute();
    }
}
