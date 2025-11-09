package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("== 명언 앱 ==");
        Scanner sc = new Scanner(System.in);
        int lastId = 0;
        WiseSaying[] wiseSayings = new WiseSaying[100];
        int wiseSayingsLastIndex = -1;


        while (true) {

            System.out.print("명령 ) ");
            String cmd = sc.nextLine().trim();

            if (cmd.equals("종료")) { // cmd에 종료 입력시 종료된다.
                break;
            } else if (cmd.equals("목록")) {
                System.out.println("번호 / 작가 / 명언 ");
                System.out.println("-------------------------");

                for (int i = wiseSayingsLastIndex; i >= 0; i--) {
                    WiseSaying wiseSaying = wiseSayings[i];

                    System.out.printf("%d / %s / %s\n", wiseSaying.id, wiseSaying.author, wiseSaying.content);
                }

            } else if (cmd.equals("등록")) {
                System.out.print("명언 : ");
                String wirteContent = sc.nextLine().trim();
                System.out.print("작가 : ");
                String author = sc.nextLine().trim();
                int id = ++lastId;
                WiseSaying wiseSaying = new WiseSaying();
                wiseSaying.id = id;
                wiseSaying.content = wirteContent;
                wiseSaying.author = author;
                wiseSayings[++wiseSayingsLastIndex] = wiseSaying;

                System.out.println("%d번 명언이 등록되었습니다.".formatted(lastId)); //4단계
            } else if (cmd.equals("삭제")) {


            }

        }
    }
}