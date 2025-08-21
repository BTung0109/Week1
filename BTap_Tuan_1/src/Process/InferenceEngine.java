package Process;

import Data.*;
import java.util.*;

public class InferenceEngine {

    public static class Ranked {
        public final String label;
        public final int totalScore;
        public final List<String> explanations;

        public Ranked(String label, int totalScore, List<String> explanations) {
            this.label = label;
            this.totalScore = totalScore;
            this.explanations = explanations;
        }
    }

    public static class InferResult {
        public final List<Ranked> ranked;
        public final List<String> trace;
        public InferResult(List<Ranked> ranked, List<String> trace) {
            this.ranked = ranked;
            this.trace = trace;
        }
    }

    private static class Agg {
        int totalScore = 0;
        LinkedHashSet<String> exps = new LinkedHashSet<>();
        void add(Recommendation r) {
            totalScore += r.score;
            if (r.explanation != null && !r.explanation.isEmpty()) {
                exps.add(r.explanation);
            }
        }
    }

    public InferResult infer(Context ctx, List<Rule> rules, int topK) {
        List<String> trace = new ArrayList<>();
        List<Recommendation> fired = new ArrayList<>();

        for (Rule r : rules) {
            try {
                if (r.when.test(ctx)) {
                    Recommendation rec = r.then.apply(ctx);
                    fired.add(rec);
                    trace.add("Kích hoạt " + r.name + " → +" + rec.score + " điểm → " + rec.label);
                }
            } catch (Exception ex) {
                trace.add("[WARN] Lỗi luật " + r.name + ": " + ex.getMessage());
            }
        }

        Map<String, Agg> agg = new HashMap<>();
        for (Recommendation rec : fired) {
            agg.computeIfAbsent(rec.label, k -> new Agg()).add(rec);
        }

        List<Ranked> ranked = new ArrayList<>();
        for (Map.Entry<String, Agg> e : agg.entrySet()) {
            ranked.add(new Ranked(e.getKey(), e.getValue().totalScore, new ArrayList<>(e.getValue().exps)));
        }
        ranked.sort((x, y) -> {
            if (y.totalScore != x.totalScore) return Integer.compare(y.totalScore, x.totalScore);
            return x.label.compareTo(y.label);
        });
        if (ranked.size() > topK) ranked = ranked.subList(0, topK);

        return new InferResult(ranked, trace);
    }
}
