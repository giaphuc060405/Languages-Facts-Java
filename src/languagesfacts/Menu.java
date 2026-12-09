import java.util.*;


public class Menu {
    Scanner scanner = new Scanner(System.in);
    private final List<Languages> languages;

    public Menu(List<Languages> languages) {
        this.languages = Objects.requireNonNull(languages, "languages must not be null");
    }

    public void renderWelcomeScreen() {
        while (true) {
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
            IO.print("Hãy chọn một số (Bấm 0 để thoát chương trình): ");

            if (!scanner.hasNext()) {
                return;
            }

            if (!scanner.hasNextInt()) {
                IO.println("Không phải số, vui lòng chọn lại");
                scanner.next();
                continue;
            };

            int choice = scanner.nextInt();
            if (choice == 0) {
                IO.println("Tạm biệt bạn! Hẹn gặp lại!");
                break;
            } else if (choice < 0 || choice > 8) {
                IO.println("Số không nằm trong phạm vi chương trình. Hãy thử lại!");
            } else {
                renderDetailScreen(choice);
            }
        }

    }

    public void renderDetailScreen(int choice) {
        do {
            Languages selected = languages.stream()
                    .filter(lang -> lang.getId() == choice)
                    .findFirst()
                    .orElse(null);
            if (selected == null) {
                IO.println("Không tìm thấy dữ liệu");
                return;
            }
            IO.println("======================================");
            IO.println(selected.getHeader().name() + " - " + selected.getHeader().tagline());
            IO.println("Năm ra đời: " + selected.getHeader().year());
            IO.println("======================================");
            IO.println("\nTổng quan: " + selected.getOverview());
            IO.println("\nỨng dụng phổ biến: ");
            for (int i = 0; i < selected.getPopular_applications().length; i++) {
                IO.println("- " + selected.getPopular_applications()[i]);
            }
            IO.println("\nAi sẽ phù hợp ? " + selected.getSuitable_for());
            IO.println("\nSự nghiệp: " + Arrays.toString(selected.getCareer_paths()));
            for (int i = 0; i < selected.getCareer_paths().length; i++) {
                IO.println("- " + selected.getCareer_paths()[i]);
            }
            IO.println("\nĐộ khó: " + selected.getDifficulty());
            IO.print("\nBấm số 9 để quay về ");
        } while (scanner.nextInt() != 9);
    }
}
