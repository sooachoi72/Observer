package hw.ch17;

public class EvenNumberGenerator extends NumberGenerator {
    private int number; // 현재 수
    private int end;    // 종룟값 (이 값은 포함하지 않음)

    public EvenNumberGenerator(int start, int end) {
        // 요구사항: start는 짝수여야 함
        if (start % 2 != 0) {
            throw new IllegalArgumentException("시작값(start)은 짝수여야 합니다.");
        }
        this.number = start;
        this.end = end;
    }

    @Override
    public int getNumber() {
        return number;
    }

    @Override
    public void execute() {
        while (number < end) {
            notifyObservers();
            number += 2; // 증가폭은 항상 2로 고정
        }
    }
}