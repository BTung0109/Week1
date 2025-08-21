package Process;

import Data.*;
import java.util.ArrayList;
import java.util.List;

public class KnowledgeBase {

    public List<Rule> build() {
        List<Rule> R = new ArrayList<>();

        // 1) Trời nóng + vừa vận động -> Nước điện giải
        R.add(new Rule(
                "HOT_SWEAT_ELECTROLYTE",
                c -> c.hotWeather && c.justExercised,
                c -> new Recommendation("Nước điện giải", 9,
                        "Trời nóng và vừa vận động: bổ sung nước + muối khoáng.")
        ));

        // 2) Cần tập trung cao + không nhạy caffeine + sáng/chiều -> Cà phê đen
        R.add(new Rule(
                "FOCUS_COFFEE",
                c -> c.needFocus >= 7 && !c.caffeineSensitive &&
                        (c.timeOfDay == TimeOfDay.MORNING || c.timeOfDay == TimeOfDay.AFTERNOON),
                c -> new Recommendation("Cà phê đen", 8,
                        "Bạn cần tập trung cao, thời điểm phù hợp, không nhạy caffeine.")
        ));

        // 3) Cần tỉnh vừa + nhạy caffeine -> Trà xanh
        R.add(new Rule(
                "FOCUS_TEA",
                c -> c.needFocus >= 4 && c.needFocus <= 6 && c.caffeineSensitive,
                c -> new Recommendation("Trà xanh", 6,
                        "Cần tỉnh táo nhẹ, bạn nhạy caffeine nên chọn trà.")
        ));

        // 4) Ban đêm + không cần tập trung -> Sữa ấm/Trà hoa cúc
        R.add(new Rule(
                "NIGHT_RELAX",
                c -> c.timeOfDay == TimeOfDay.NIGHT && c.needFocus <= 3,
                c -> new Recommendation("Sữa ấm/Trà hoa cúc (decaf)", 7,
                        "Ban đêm nên thư giãn, tránh caffeine để ngủ tốt.")
        ));

        // 5) Dạ dày yếu -> Sữa ấm hoặc nước ấm
        R.add(new Rule(
                "STOMACH_SAFE",
                c -> c.stomachIssue,
                c -> new Recommendation("Sữa ấm hoặc nước ấm", 7,
                        "Dạ dày nhạy cảm: tránh đồ chua và caffeine mạnh.")
        ));

        // 6) Hơi đói + không đau dạ dày -> Nước cam
        R.add(new Rule(
                "HUNGRY_JUICE",
                c -> c.hungry >= 5 && !c.stomachIssue,
                c -> new Recommendation("Nước cam", 6,
                        "Bạn hơi đói, bổ sung vitamin C giúp tỉnh táo nhẹ.")
        ));

        // 7) Tiết kiệm hoặc không cần tập trung -> Nước lọc
        R.add(new Rule(
                "BUDGET_WATER",
                c -> c.budgetLow || c.needFocus <= 3,
                c -> new Recommendation("Nước lọc", 5,
                        "Giải pháp tốt-đơn giản-tiết kiệm, phù hợp mọi lúc.")
        ));

        // 8) Sáng + ngủ <6h + nhạy caffeine -> Trà ấm
        R.add(new Rule(
                "SLEEP_LOW_TEA",
                c -> c.timeOfDay == TimeOfDay.MORNING && c.sleptLt6h && c.caffeineSensitive,
                c -> new Recommendation("Trà ấm", 6,
                        "Thiếu ngủ nhưng nhạy caffeine: trà ấm nhẹ hơn cà phê.")
        ));

        // 9) Sáng + ngủ <6h + không nhạy caffeine -> Cà phê sữa
        R.add(new Rule(
                "SLEEP_LOW_COFFEE_MILK",
                c -> c.timeOfDay == TimeOfDay.MORNING && c.sleptLt6h && !c.caffeineSensitive,
                c -> new Recommendation("Cà phê sữa", 7,
                        "Thiếu ngủ sáng sớm: thêm chút sữa cho êm dạ.")
        ));

        // 10) Fallback (luôn đúng, điểm thấp)
        R.add(new Rule(
                "FALLBACK_WATER",
                c -> true,
                c -> new Recommendation("Nước lọc", 4,
                        "Luôn là lựa chọn lành mạnh và an toàn.")
        ));

        return R;
    }
}
