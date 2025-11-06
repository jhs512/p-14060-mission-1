package com.back.service;

import com.back.domain.WiseSaying;

import java.util.ArrayList;
import java.util.Scanner;

public class WiseSayingService {

    public static void registration(Scanner sc, int wiseSayingLastindex, ArrayList<WiseSaying> wiseSaying) {
        System.out.print("명언 : ");
        String content = sc.nextLine().trim();
        System.out.print("작가 : ");
        String auhor = sc.nextLine().trim();

        WiseSaying say = new WiseSaying();
        say.id = wiseSayingLastindex;
        say.content = content;
        say.author = auhor;
        wiseSaying.add(say);
        System.out.println("%d번 명언이 등록되었습니다.".formatted(say.id));
    }

    public static void check(ArrayList<WiseSaying> wiseSaying) {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");

        for (int i = wiseSaying.size() - 1; i >= 0; i--) {
            WiseSaying say = wiseSaying.get(i);
            System.out.println("%d / %s / %s".formatted(say.id, say.author, say.content));
        }

    }

    public static void delete(ArrayList<WiseSaying> wiseSaying, int num) {
        int idx = -1;

        for (int i = 0; i < wiseSaying.size(); i++) {
            if (wiseSaying.get(i).id == num) {
                idx = i;
            }
        }
        if (idx != -1) {
            wiseSaying.remove(idx);
            System.out.println("%d번 명언이 삭제되었습니다..".formatted(num));
        } else {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(num));
        }
    }

    public static void put(Scanner sc, ArrayList<WiseSaying> wiseSayings, int num) {
        int idx = -1;
        for (int i = 0; i < wiseSayings.size(); i++) {
            if (wiseSayings.get(i).id == num) {
                idx = i;
            }
        }

        if (idx != -1) {

            System.out.println("명언(기존) : " + wiseSayings.get(idx).content);

            System.out.print("명언 : ");
            String content = sc.nextLine().trim();

            System.out.println("작가(기존) : " + wiseSayings.get(idx).author);
            System.out.print("작가 : ");
            String auhor = sc.nextLine().trim();

            wiseSayings.get(idx).content = content;
            wiseSayings.get(idx).author = auhor;
        }
    }


}
