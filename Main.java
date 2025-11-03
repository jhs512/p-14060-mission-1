package com.back;

import java.util.Scanner;

// 최대한 라이브러리를 사용하지 않고 구현
public class Main {
    public static void main(String[] args) {
        // 작가명(author)와 명언내용(content)에는 특수문자를 입력하지 않는다
        String author;
        String[] authorArr = new String[50];
        String content;
        String[] contentArr = new String[50];
        int contentArrInd = 0;
        int deleteNum;
        int updateNum;
        String cmd;
        String tempStr;
        Scanner sc = new Scanner(System.in);

        System.out.println("== 명언 앱 ==");
        System.out.print("명령) ");
        cmd = sc.nextLine();
        while (true) {
            if (cmd.compareTo("종료") == 0) {
                return;
            }
            else if (cmd.compareTo("등록") == 0) {
                System.out.print("명언 : ");
                content = sc.nextLine();
                contentArr[contentArrInd] = content;
                System.out.print("작가 : ");
                author = sc.nextLine();
                authorArr[contentArrInd++] = author;
                System.out.println(contentArrInd + "번 명언이 등록되었습니다.");
            }
            else if(cmd.compareTo("목록") == 0){
                System.out.println(" 번호 / 작가 / 명언\n------------------------");
                for(int i = contentArrInd - 1 ; i >= 0 ; i--){
                    if(authorArr[i] != null) {
                        System.out.println(i + 1 + " / " + authorArr[i] + " / " + contentArr[i]);
                    }
                }
            }
            else if(cmd.substring(0, 2).compareTo("삭제") == 0){
/*                tempStr = cmd.substring(2, cmd.length());
                if (cmd.substring(2, 6).compareTo("?id=") == 0) {
                }*/
                deleteNum = Integer.parseInt(cmd.substring(6, cmd.length()));
                if(contentArr[deleteNum - 1] == null){
                    System.out.println(deleteNum + "번 명언은 존재하지 않습니다.");
                }
                else{
                    contentArr[deleteNum - 1] = null;
                    authorArr[deleteNum - 1] = null;
                    System.out.println(deleteNum + "번 명언이 삭제되었습니다.");
                }
            }
            else if(cmd.substring(0, 2).compareTo("수정") == 0){
                updateNum = Integer.parseInt(cmd.substring(6, cmd.length()));
                if(contentArr[updateNum - 1] == null){
                    System.out.println(updateNum + "번 명언은 존재하지 않습니다.");
                }
                else{
                    System.out.println("명언(기존) : " + contentArr[updateNum - 1]);
                    System.out.print("명언 : ");
                    content = sc.nextLine();
                    System.out.println("작가(기존) : " + authorArr[updateNum - 1]);
                    System.out.print("작가 : ");
                    author = sc.nextLine();
                    contentArr[updateNum - 1] = content;
                    authorArr[updateNum - 1] = author;
                }
            }
            System.out.print("명령) ");
            cmd = sc.nextLine();
        }

    }
}