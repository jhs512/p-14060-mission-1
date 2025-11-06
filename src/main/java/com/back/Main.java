package com.back;

import com.back.domain.WiseSaying;
import com.back.service.WiseSayingService;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // 사용자 입력을 위한 스캐너 변수 선언
        ArrayList<WiseSaying> wiseSaying = new ArrayList<>(); // 가변 길이를 위해 리스트로 선언
        int wiseSayingLastindex = 0; // 마지막 인덱스를 저장

        System.out.println("== 명언 앱==");

        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine().trim(); // trim()으로 공백 제거
            if (cmd.equals("등록")) {
                wiseSayingLastindex++;
                WiseSayingService.registration(sc, wiseSayingLastindex, wiseSaying);
            } else if (cmd.equals("목록")) {
                WiseSayingService.check(wiseSaying);
            } else if (cmd.startsWith("삭제")) {
                String[] split = cmd.split("=");
                int id = Integer.parseInt(split[1]);
                WiseSayingService.delete(wiseSaying, id);
            } else if (cmd.startsWith("수정")) {
                String[] split = cmd.split("=");
                int id = Integer.parseInt(split[1]);
                WiseSayingService.put(sc, wiseSaying, id);

            } else if (cmd.equals("종료")) {
                break;
            }
        }
    }
}
