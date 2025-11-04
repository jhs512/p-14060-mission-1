package com.back;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static int idx = 1;
    static boolean status = true;
    static List<Quotes> quotes = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("== 명언 앱 ==");

        while (status) {
            controller(inputCommand());
        }

        sc.close();
    }

    public static String inputCommand() {
        System.out.print("명령) ");
        String input = sc.nextLine();
        return input.trim();
    }

    public static void controller(String input) {
        if (input.equals("등록")) {
            System.out.print("명언 : ");
            String quote = sc.nextLine().trim();
            System.out.print("작가 : ");
            String author = sc.nextLine().trim();
            quotes.add(new Quotes(idx, quote, author));
            System.out.println("%d번 명언이 등록되었습니다.".formatted(idx));
            idx++;
        }

        else if (input.equals("목록")) {
            System.out.println("번호 / 작가 / 명언");
            System.out.println("----------------------");
            for (Quotes token : quotes) {
                System.out.println("%s / %s / %s".formatted(token.idx, token.author, token.quote));
            }
        }

        else if (input.equals("종료")) {
            status = false;
        }

        else if (input.startsWith("삭제?id!")) {
            String[] tokens = input.split("=");
            String del_idx = tokens[1];

            boolean removed = quotes.removeIf(quote -> del_idx.equals(Integer.toString(quote.idx)));
            if (removed) {
                System.out.println("%s번 명언이 삭제되었습니다.".formatted(del_idx));
            }
            else {
                System.out.println("%s번 명언은 존재하지 않습니다.".formatted(del_idx));
            }
        }

        else if (input.startsWith("수정?id!")) {
            String[] tokens = input.split("=");
            String modi_idx = tokens[1];
            boolean modified = false;

            for (Quotes token : quotes){
                if (modi_idx.equals(Integer.toString(token.idx))){
                    System.out.println("명언(기존) : %s".formatted(token.quote));
                    System.out.print("명언 : ");
                    token.quote = sc.nextLine().trim();

                    System.out.println("작가(기존) : %s".formatted(token.author));
                    System.out.print("작가 : ");
                    token.author = sc.nextLine().trim();

                    modified = true;
                }
            }
            if (!modified) {System.out.println("%s번 명언은 존재하지 않습니다.".formatted(modi_idx));}
        }
    }



}
