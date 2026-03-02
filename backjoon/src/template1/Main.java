package template1;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        //솔루션 코드 작성
        System.out.println("Hello World!");

        bw.write("정답");
        bw.flush();
        bw.close();
        br.close();
    }

    public static void main(String[] args) throws IOException {

        solution();
    }
}