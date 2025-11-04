package com.back;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("명언 앱을 시작합니다. 단계(숫자)를 입력하세요.");
        System.out.println("입력 : ");

        String number = sc.nextLine().trim();

        System.out.println(sc + "번 이 시작되었습니다.");

        switch (number) {
            case "1":
                Step1();
                break;
            case "2":
                Step2();
                break;
            case "3":
                Step3();
                break;
            case "5":
                Step5();
                break;
            case "6":
                Step6();
                break;
            case "8":
                Step8();
                break;
            default:
                System.out.println("해당 단계는 존재하지 않습니다.");
        }

        sc.close();

    }
    //1단계
    public static void Step1() {
        System.out.println("== 명언 앱 ==");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("명령) ");

            String command = sc.nextLine().trim();
            if (command.equals("종료")) {
                break;
            }
        }
        sc.close();
    }

    //2단계
    public static void Step2() {
        System.out.println("== 명언 앱 ==");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("명령) ");

            String command = sc.nextLine().trim();
            if (command.equals("종료")) {
                break;
            }
            else if (command.equals("등록")) {
                System.out.print("명언 : ");
                String register = sc.nextLine().trim();

                System.out.print("작가 : ");
                String author = sc.nextLine().trim();

                System.out.println("명언 : " + register);
                System.out.println("작가 : " + author);
            }
        }
        sc.close();

    }


    //3단계 // 4단계 통합
    public static void Step3() {
        System.out.println("== 명언 앱 ==");
        Scanner sc = new Scanner(System.in);

        int id = 1;

        while (true) {
            System.out.print("명령) ");
            String command = sc.nextLine().trim();

            if (command.equals("종료")) {
                break;
            }
            else if (command.equals("등록")) {
                System.out.print("명언 : ");
                String register = sc.nextLine().trim();

                System.out.print("작가 : ");
                String author = sc.nextLine().trim();

                System.out.println("명언 : " + register);
                System.out.println("작가 : " + author);
                System.out.println(id++ + "번 명언이 등록되었습니다.");

            }
        }
        sc.close();
    }


    //5단계
    static class Quote {

        int id;
        String content;
        String author;

        Quote(int id, String content, String author) {
            this.id = id;
            this.content = content;
            this.author = author;
        }
    }
    public static void Step5() {
        List<Quote> databox = new ArrayList<>();

        System.out.println("== 명언 앱 ==");
        Scanner sc = new Scanner(System.in);

        int id = 1;

        label:
        while (true) {
            System.out.print("명령) ");
            String command = sc.nextLine().trim();

            switch (command) {
                case "종료":
                    break label;
                case "등록":
                    System.out.print("명언 : ");
                    String content = sc.nextLine().trim();

                    System.out.print("작가 : ");
                    String author = sc.nextLine().trim();

                    databox.add(new Quote(id, content, author));
                    System.out.println(id + "번 명언이 등록되었습니다.");
                    id++;
                    break;
                case "목록":
                    System.out.println("번호 / 작가 / 명언");
                    for (Quote data : databox) {
                        System.out.println(data.id + " / " + data.author + " / " + data.content);
                    }
                    break;
            }
        }
        sc.close();
    }

    //6단계 - 7단계 통합
    public static void Step6() {
        List<Quote> databox = new ArrayList<>();

        System.out.println("== 명언 앱 ==");
        Scanner sc = new Scanner(System.in);

        int id = 1;

        label:
        while (true) {
            System.out.print("명령) ");
            String command = sc.nextLine().trim();

            switch (command) {
                case "종료":
                    break label;
                case "등록":
                    System.out.print("명언 : ");
                    String content = sc.nextLine().trim();

                    System.out.print("작가 : ");
                    String author = sc.nextLine().trim();

                    databox.add(new Quote(id, content, author));
                    System.out.println(id + "번 명언이 등록되었습니다.");
                    id++;
                    break;
                case "목록":
                    System.out.println("번호 / 작가 / 명언");
                    for (Quote data : databox) {
                        System.out.println(data.id + " / " + data.author + " / " + data.content);
                    }
                    break;
                case "삭제":
                    while (true) {
                        System.out.print("삭제할 명언의 번호를 입력) ");
                        String number = sc.nextLine().trim();

                        int num = Integer.parseInt(number);

                        if (num >= 1 && num <= databox.size()) {
                            databox.removeIf(quote -> quote.id == num);
                            System.out.print(num + "번 명언이 삭제되었습니다.");
                            break;
                        } else {
                            System.out.println(num + "번 명언은 존재하지 않습니다.");
                        }
                    }
                    break;
            }
        }
        sc.close();
    }


    //8단계
    public static void Step8() {
        List<Quote> databox = new ArrayList<>();

        System.out.println("== 명언 앱 ==");
        Scanner sc = new Scanner(System.in);

        int id = 1;

        label:
        while (true) {
            System.out.print("명령) ");
            String command = sc.nextLine().trim();

            switch (command) {
                case "종료":
                    break label;
                case "등록":
                    System.out.print("명언 : ");
                    String content = sc.nextLine().trim();

                    System.out.print("작가 : ");
                    String author = sc.nextLine().trim();

                    databox.add(new Quote(id, content, author));
                    System.out.println(id + "번 명언이 등록되었습니다.");
                    id++;
                    break;
                case "목록":
                    System.out.println("번호 / 작가 / 명언");
                    for (Quote data : databox) {
                        System.out.println(data.id + " / " + data.author + " / " + data.content);
                    }
                    break;
                case "삭제":
                    while (true) {
                        System.out.print("삭제할 명언의 번호를 입력) ");
                        String number = sc.nextLine().trim();

                        int num = Integer.parseInt(number);

                        boolean exists = false;
                        for (Quote q : databox) {
                            if (q.id == num) {
                                exists = true;
                                break;
                            }
                        }

                        if (num >= 1 && exists) {
                            databox.removeIf(quote -> quote.id == num);
                            System.out.print(num + "번 명언이 삭제되었습니다.");
                            break;
                        } else {
                            System.out.println(num + "번 명언은 존재하지 않습니다.");
                        }
                    }
                    break;
                case "수정":
                    while (true) {
                        System.out.print("수정할 명언의 번호를 입력) ");
                        String number = sc.nextLine().trim();

                        int num = Integer.parseInt(number);

                        boolean exists = false;
                        Quote target = null;
                        for (Quote q : databox) {
                            if (q.id == num) {
                                exists = true;
                                target = q;
                                break;
                            }
                        }

                        if (num >= 1 && exists) {
                            System.out.println("명언(기존) : " + target.content);
                            System.out.print("새 명언) ");
                            String newContent = sc.nextLine();

                            System.out.println("작가(기존) : " + target.author);
                            System.out.print("새 작가) ");
                            String newAuthor = sc.nextLine();

                            target.content = newContent;
                            target.author = newAuthor;

                            System.out.println("수정이 완료되었습니다.");
                            break;
                        } else {
                            System.out.println(num + "번 명언은 존재하지 않습니다.");
                        }
                    }
                    break;
            }

        }
        sc.close();
    }

}
