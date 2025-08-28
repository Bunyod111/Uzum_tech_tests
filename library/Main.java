import java.util.*;

class Book {
    int id;
    String title;
    String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return id + ": " + title + " | " + author;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, Book> books = new LinkedHashMap<>();
        int nextId = 1;

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String cmd = line.split("\\s+", 2)[0].toUpperCase();
            if (cmd.equals("EXIT")) break;

            if (cmd.equals("ADD")) {
                String rest = line.length() > 3 ? line.substring(4) : "";
                String[] p = rest.split("\\|", 2);
                if (p.length < 2) {
                    System.out.println("Usage: ADD <title>|<author>");
                    continue;
                }
                Book b = new Book(nextId++, p[0].trim(), p[1].trim());
                books.put(b.id, b);
                System.out.println("Added: " + b);
            } else if (cmd.equals("LIST")) {
                if (books.isEmpty()) {
                    System.out.println("(empty)");
                } else {
                    for (Book b : books.values()) System.out.println(b);
                }
            } else if (cmd.equals("GET")) {
                String[] sp = line.split("\\s+");
                if (sp.length < 2) {
                    System.out.println("Usage: GET <id>");
                    continue;
                }
                int id = Integer.parseInt(sp[1]);
                Book b = books.get(id);
                System.out.println(b == null ? "Not found" : b.toString());
            } else if (cmd.equals("DELETE")) {
                String[] sp = line.split("\\s+");
                if (sp.length < 2) {
                    System.out.println("Usage: DELETE <id>");
                    continue;
                }
                int id = Integer.parseInt(sp[1]);
                if (books.remove(id) != null) System.out.println("Deleted");
                else System.out.println("Not found");
            } else {
                System.out.println("Unknown command");
            }
        }
    }
}
