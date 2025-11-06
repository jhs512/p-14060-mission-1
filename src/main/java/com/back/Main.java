package com.back;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("== 명언 앱 ==");

        List<WiseSaying> WiseSayList = new ArrayList<>();
        int lastId = 0;

        String command = "";

        while (true){

            System.out.print("명령) ");
            command = sc.nextLine().trim();

        if(command.equals("종료")) {
            break;
        }else if(command.equals("등록")){
            lastId ++;
            List<WiseSaying> WSC = new ArrayList<>();
            System.out.print("명언 : ");
            String saying = sc.nextLine().trim();
            System.out.print("작가 : ");
            String author = sc.nextLine().trim();

            WiseSaying ws = new WiseSaying(lastId, author, saying);
            WiseSayList.add(ws);
            System.out.println(lastId + "번 명언이 등록되었습니다.");
        }else if(command.equals("목록")){
            System.out.println("번호 / 작가 / 명언");
            System.out.println("----------------------");

            for(int i = WiseSayList.size() - 1; i >= 0; i--){

                WiseSaying ws = WiseSayList.get(i);

                System.out.println(ws.num + " / " + ws.name + " / " + ws.wiseSaying);

            }
        }else if(command.startsWith("삭제?id=")) {
            String cmdId = command.replace("삭제?id=", "");
            int cmdNum = Integer.parseInt(cmdId);

            int found = -1;

            for(int i = 0; i < WiseSayList.size(); i++){
                if(WiseSayList.get(i).num == cmdNum){
                    found = i;
                    break;
                }
            }

                if(found != -1){
                   WiseSayList.remove(found);
                   System.out.println(cmdNum + "번 명언이 삭제되었습니다.");
                }else{
                    System.out.println(cmdNum + "번 명언은 존재하지 않습니다.");
                }

        } else if(command.startsWith("수정?id=")) {
            String comId = command.replace("수정?id=", "");
            int comNum = Integer.parseInt(comId);

            int found = -1;

            for(int i = 0; i < WiseSayList.size(); i++){
                if(WiseSayList.get(i).num == comNum){
                    found = i;
                    break;
                }
            }


            if(found != -1){
                System.out.println("명언(기존) : " + WiseSayList.get(found).wiseSaying);
                System.out.print("명언 : ");
                String wiseUpdate = sc.nextLine();
                WiseSayList.get(found).wiseSaying = wiseUpdate;

                System.out.println("작가(기존) : " + WiseSayList.get(found).name);
                System.out.print("작가 : ");
                String nameUpdate = sc.nextLine();
                WiseSayList.get(found).name = nameUpdate;
            }else {
                System.out.println(comNum + "번 명언은 존재하지 않습니다.");
            }

        }


        }
    }
}

class WiseSaying {
    int num;
    String name;
    String wiseSaying;

    WiseSaying(int num, String name, String wiseSaying){
        this.num = num;
        this.name = name;
        this.wiseSaying = wiseSaying;
    }

}