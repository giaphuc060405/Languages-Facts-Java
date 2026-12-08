import java.util.*;
import java.io.IOException;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    List<Languages> languages;

    public Menu() {
        List<Languages> loaded;
        try {
            loaded = new LanguagesRepository().getLanguages();
        } catch (IOException e) {
            IO.println(e.getMessage());
            loaded = Collections.emptyList();
        }
    }

    public void renderWelcomeScreen() {
        IO.print("\033[H\033[2J");
        System.out.flush();
        IO.println("=======HẪY CHỌN NGÔN NGỮ MÀ BẠN MUỐN TÌM HIỂU=======");
        IO.println("1.C");
        IO.println("2.Java");
        IO.println("3.C#");
        IO.println("4.Python");
        IO.println("5.Golang");
        IO.println("6.Rust");
        IO.println("7.C++");
        IO.println("8.Javascript");
        IO.println("=====================================================");
        IO.println("Hãy chọn một số (Bấm 0 để thoát chương trình): ");
        int choice = scanner.nextInt();
    }

    public void renderDetailScreen(int choice) {
        Languages selected = languages.stream()
                .filter(lang -> lang.getId() == choice)
                .findFirst()
                .orElse(null);
    }
}
