package template2;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class TestCaseInputBuilder {
    private final StringBuilder stringBuilder = new StringBuilder();

    public TestCaseInputBuilder inputLine(String text) {
        stringBuilder.append(text).append("\n");
        return this;
    }

    public void run(String[] args) throws IOException {
        inputStringToSystem();  // 콘솔 입력 수행
        Main.main(args);  // 문제풀이 코드 실행
        stringBuilder.setLength(0);  // StringBuilder 초기화
        System.out.println("==============");
    }

    private void inputStringToSystem() {
        System.setIn(new ByteArrayInputStream(getBytesForSystemSetIn()));
    }

    private byte[] getBytesForSystemSetIn() {
        return stringBuilder.toString().getBytes();
    }
}
