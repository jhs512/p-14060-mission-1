import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class App {
    private final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private final List<Quote> quotes = new ArrayList<>();
    private int id = 1;

    void start() throws IOException {
        System.out.println("== 명언 앱 ==");
        while (true) {
            System.out.print("명령) ");
            String command = readLineTrim();

            if (command.equals("종료")) {
                exit();
            } else if (command.equals("등록")) {
                register();
            } else if (command.equals("목록")) {
                list();
            } else if (command.startsWith("삭제?id=")) {
                delete(command);
            } else if (command.startsWith("수정?id=")) {
                edit(command);
            }
        }
    }

    private void exit() {
        System.exit(0);
    }

    private void register() throws IOException {
        System.out.print("명언 : ");
        String text = readLineTrim();
        System.out.print("작가 : ");
        String author = readLineTrim();

        Quote q = new Quote(id++, text, author);
        quotes.add(q);
        System.out.println(q.id + "번 명언이 등록되었습니다.");
    }

    private void list() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");

        for (int i = quotes.size() - 1; i >= 0; i--) {
            Quote q = quotes.get(i);
            System.out.println("%d / %s / %s".formatted(q.id, q.author, q.text));
        }
    }

    private void delete(String command) {
        int n = Integer.parseInt(command.substring("삭제?id=".length()));
        boolean removeCheck = quotes.removeIf(q -> q.id == n);
        if (removeCheck) {
            System.out.println(n + "번 명언이 삭제되었습니다.");
        } else {
            System.out.println(n + "번 명언은 존재하지 않습니다.");
        }

    }

    private void edit(String command) throws IOException {
        int n = Integer.parseInt(command.substring("수정?id=".length()));

        Quote target = null;
        for (Quote q : quotes) {
            if (q.id == n) {
                target = q;
                break;
            }
        }

        if (target == null) {
            System.out.println(n + "번 명언은 존재하지 않습니다.");
            return;
        }

        System.out.println("명언(기존): " + target.text);
        System.out.print("명언 : ");
        String newText = readLineTrim();

        System.out.println("작가(기존): " + target.author);
        System.out.print("작가 : ");
        String newAuthor = readLineTrim();

        target.text = newText;
        target.author = newAuthor;
    }

    private String readLineTrim() throws IOException {
        String s = br.readLine();
        return s.trim();
    }

    private static class Quote {
        final int id;
        String text;
        String author;

        private Quote(int id, String text, String author) {
            this.id = id;
            this.text = text;
            this.author = author;
        }
    }
}
