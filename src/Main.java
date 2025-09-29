import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt(); // عدد الاختبارات

        // كلمة "codeforces"
        String target = "codeforces";

        for (int i = 0; i < t; i++) {
            char c = scanner.next().charAt(0); // قراءة الحرف

            if (target.contains(String.valueOf(c))) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

        scanner.close();
    }
}