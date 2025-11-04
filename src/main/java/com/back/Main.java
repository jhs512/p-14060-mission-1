package com.back;
import java.util.ArrayList;
import java.util.Scanner;

class WiseSaying{
    int id;
    String content;
    String author;

    WiseSaying(int id, String content, String author){
        this.id = id;
        this.content = content;
        this.author = author;
    }
}
public class Main {
    static void main() {
        System.out.println("== 명언 앱 ==");
        Scanner sc = new Scanner(System.in);
        int cnt = 0;
        ArrayList<WiseSaying> wiseSayings = new ArrayList<>();

        while(true){
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("종료")){
                break;
            }
            else if(cmd.equals("등록")){
                cnt += 1;
                System.out.print("명언 : ");
                String content = sc.nextLine();
                System.out.print("작가 : ");
                String author = sc.nextLine();
                System.out.println(cnt+"번 명언이 등록되었습니다.");
                wiseSayings.add(new WiseSaying(cnt, content, author));
            }
            else if(cmd.equals("목록")){
                System.out.println("번호/ 작가 / 명언");
                System.out.println(("---------------------"));
                for (WiseSaying ws : wiseSayings) {
                    System.out.println(ws.id +  " / " + ws.author + " / " + ws.content);
                }
            }
            else if(cmd.startsWith("삭제?id=")){
                int deleteId = Integer.parseInt(cmd.substring(cmd.indexOf("?id=") + 4));
                boolean removed = wiseSayings.removeIf(ws -> ws.id == deleteId);
                if (removed){
                    System.out.println(deleteId + "번 명언이 삭제되었습니다.");
                }
                else{
                    System.out.println(deleteId + "번 명언은 존재하지 않습니다.");
                }
            }
            else if(cmd.startsWith("수정?id=")){
                int targetId = Integer.parseInt(cmd.substring(cmd.indexOf("?id=") + 4));

                WiseSaying target = null;
                for (WiseSaying ws : wiseSayings) {
                    if (ws.id == targetId){
                        target = ws;
                        break;
                    }
                }

                if  (target == null){
                    System.out.println(targetId+"번 명언은 존재하지 않습니다.");
                }
                else {
                    System.out.println("명언(기존) : " + target.content);
                    System.out.print("명언 : ");
                    target.content = sc.nextLine();
                    System.out.println("작가(기존) : " + target.author);
                    System.out.print("작가 : ");
                    target.author = sc.nextLine();
                }
            }

        }
    }
}

