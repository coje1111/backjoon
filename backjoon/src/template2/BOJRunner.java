package template2;

import java.io.IOException;

public class BOJRunner {
    public static void main(String[] args) throws IOException {
        TestCaseInputBuilder input = new TestCaseInputBuilder();

        // 예제 1)
        input.inputLine("4 5 1")
                .inputLine("1 2")
                .inputLine("1 3")
                .inputLine("1 4")
                .inputLine("2 4")
                .inputLine("3 4")
                .run(args);

        // 예제 2)
        input.inputLine("5 5 3")
                .inputLine("5 4")
                .inputLine("5 2")
                .inputLine("1 2")
                .inputLine("3 4")
                .inputLine("3 1")
                .run(args);
    }
}