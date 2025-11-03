package com.back;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static int idx = 1;
    static boolean status = true;
    static List<String[]> quotes = new ArrayList<>();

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
            quotes.add(new String[]{Integer.toString(idx), quote, author});
            System.out.println(idx + "번 명언이 등록되었습니다.");
            idx++;
        }

        else if (input.equals("목록")) {
            System.out.println("번호 / 작가 / 명언");
            System.out.println("----------------------");
            for (String[] quote : quotes) {
                System.out.println(quote[0] +" / "+ quote[1] +" / "+ quote[2]);
            }
        }

        else if (input.equals("종료")) {
            status = false;
        }

        else if (input.startsWith("삭제?id")) {
            String[] tokens = input.split("=");
            String del_idx = tokens[1];

            boolean removed = quotes.removeIf(arr -> del_idx.equals(arr[0]));
            if (removed) {
                System.out.println(del_idx + "번 명언이 삭제되었습니다.");
            }
            else {
                System.out.println(del_idx + "번 명언은 존재하지 않습니다.");
            }
        }

        else if (input.startsWith("수정")) {
            String[] tokens = input.split("=");
            String modi_idx = tokens[1];
            boolean modified = false;

            for (String[] quote : quotes){
                if (modi_idx.equals(quote[0])){
                    System.out.println("명언(기존) : " + quote[1]);
                    System.out.print("명언 : ");
                    quote[1] = sc.nextLine().trim();

                    System.out.println("작가(기존) : " + quote[2]);
                    System.out.print("작가 : ");
                    quote[2] = sc.nextLine().trim();

                    modified = true;
                }
            }
            if (!modified) {System.out.println(modi_idx + "번 명언은 존재하지 않습니다.");}
        }
    }



}
