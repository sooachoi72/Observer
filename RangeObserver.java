package hw.ch17; // 소문자 패키지 규칙 준수

public class RangeObserver implements Observer {
    @Override
    public void update(NumberGenerator generator) {
        int number = generator.getNumber();
        String rangeLabel = "";

        if (number >= 0 && number < 10) {
            rangeLabel = "Low";
        } else if (number >= 10 && number < 20) {
            rangeLabel = "Mid";
        } else if (number >= 20) {
            rangeLabel = "High";
        }

        System.out.println("RangeObserver: [" + rangeLabel + "] " + number);
        
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            // 예외 처리
        }
    }
}