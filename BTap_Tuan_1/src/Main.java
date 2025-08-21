import Data.*;
import Process.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static TimeOfDay askTimeOfDay(Scanner sc) {
        while (true) {
            System.out.print("Bây giờ là buổi (m/a/n) [morning/afternoon/night]: ");
            String s = sc.nextLine().trim().toLowerCase();
            switch (s) {
                case "m": return TimeOfDay.MORNING;
                case "a": return TimeOfDay.AFTERNOON;
                case "n": return TimeOfDay.NIGHT;
                default: System.out.println("  → Chọn m/a/n nhé.");
            }
        }
    }

    private static int askInt(Scanner sc, String prompt, int lo, int hi) {
        while (true) {
            System.out.print(prompt + " [" + lo + "-" + hi + "]: ");
            String s = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v >= lo && v <= hi) return v;
            } catch (NumberFormatException ignored) {}
            System.out.println("  → Nhập số hợp lệ trong [" + lo + "," + hi + "].");
        }
    }

    private static boolean askYesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("  → Trả lời y/n giúp mình nhé.");
        }
    }

    private static Context collectContext(Scanner sc) {
        System.out.println("\nTrả lời nhanh vài câu để gợi ý đồ uống:");
        Context c = new Context();
        c.timeOfDay = askTimeOfDay(sc);
        c.needFocus = askInt(sc, "Bạn cần tập trung ở mức nào", 0, 10);
        c.hotWeather = askYesNo(sc, "Trời nóng/oi bức?");
        c.justExercised = askYesNo(sc, "Vừa vận động/đổ mồ hôi?");
        c.caffeineSensitive = askYesNo(sc, "Bạn nhạy với caffeine?");
        c.sleptLt6h = askYesNo(sc, "Đêm qua ngủ < 6 tiếng?");
        c.hungry = askInt(sc, "Mức đói hiện tại", 0, 10);
        c.stomachIssue = askYesNo(sc, "Dạ dày đang khó chịu/đau?");
        c.budgetLow = askYesNo(sc, "Bạn muốn tiết kiệm chi phí tối đa?");
        return c;
    }

    public static void main(String[] args) {
        System.out.println("=== DrinkBot - Chat Box (3-layer, Data/Process/Main) ===");

        KnowledgeBase kb = new KnowledgeBase();
        List<Rule> rules = kb.build();

        InferenceEngine engine = new InferenceEngine();

        try (Scanner sc = new Scanner(System.in)) {
            Context ctx = collectContext(sc);
            InferenceEngine.InferResult res = engine.infer(ctx, rules, 3);

            System.out.println("\n--- TRACE MÁY SUY LUẬN ---");
            for (String t : res.trace) {
                System.out.println("• " + t);
            }

            System.out.println("\n=== GỢI Ý HÀNG ĐẦU ===");
            int i = 1;
            for (InferenceEngine.Ranked r : res.ranked) {
                System.out.println(i + ". " + r.label + "  [điểm: " + r.totalScore + "]");
                for (String e : r.explanations) {
                    System.out.println("   - " + e);
                }
                i++;
            }
        }
    }
}
