package com.back;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String command = "";
        int cnt = 0;
        ArrayList<Quote> quotes = new ArrayList<Quote>();

        System.out.println("== 명언 앱 ==");
        while (!command.equals("종료")) {
            String quote = "";
            String artist = "";

            System.out.print("명령) ");
            command = sc.nextLine();

            if (command.equals("등록")) {
                System.out.print("명언: ");
                quote = sc.nextLine();
                System.out.print("작가: ");
                artist = sc.nextLine();
                System.out.println(++cnt + "번 명언이 등록되었습니다.");

                Quote q = new Quote(cnt, artist, quote);
                quotes.add(q);
            } else if (command.equals("목록")) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");
                for (int i = quotes.size() - 1; i >= 0; i--) {
                    System.out.println(quotes.get(i));
                }
            } else if (command.startsWith("삭제")) {
                int idToRemove = Integer.parseInt(command.replace("삭제?id=", ""));
                boolean removed = quotes.removeIf(q -> q.getId() == idToRemove);
                if (removed) {
                    System.out.println(idToRemove + "번 명언이 삭제되었습니다.");
                } else {
                    System.out.println(idToRemove + "번 명언은 존재하지 않습니다.");
                }

            } else if (command.startsWith("수정")) {
                int idToUpdate = Integer.parseInt(command.replace("수정?id=", ""));
                Quote quoteToUpdate = null;
                for (Quote i : quotes) {
                    if (i.getId() == idToUpdate) {
                        quoteToUpdate = i;
                        break;
                    }
                }

                if (quoteToUpdate == null) {
                    System.out.println(idToUpdate + "번 명언은 존재하지 않습니다.");
                    continue;
                }


                System.out.println("명언(기존): " + quoteToUpdate.getContent());
                System.out.print("명언: ");
                quote = sc.nextLine();
                System.out.println("작가(기존): " + quoteToUpdate.getArtist());
                System.out.print("작가: ");
                artist = sc.nextLine();

                quoteToUpdate.setArtist(artist);
                quoteToUpdate.setContent(quote);
            }
        }
    }
}

class Quote {
    private int id;
    private String artist;
    private String content;

    public Quote(int id, String artist, String content) {
        this.id = id;
        this.artist = artist;
        this.content = content;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return id + " / " + artist + " / " + content;
    }
}