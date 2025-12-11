import java.util.*;

public class Coding area {

    static List<String> readAllLines(Scanner sc) {
        List<String> lines = new ArrayList<>();
        while (sc.hasNextLine()) {
            lines.add(sc.nextLine());
        }
        return lines;
    }

    static Object[] parseInput(List<String> lines) {
        int n = 0, idx = 0;
        while (idx < lines.size()) {
            String s = lines.get(idx).trim();
            if (!s.isEmpty()) {
                try {
                    n = Integer.parseInt(s);
                    idx++;
                    break;
                } catch (Exception e) {
                    idx++;
                    continue;
                }
            }
            idx++;
        }
        while (idx < lines.size() && !lines.get(idx).trim().equalsIgnoreCase("shuffled")) {
            idx++;
        }
        idx++;
        List<String> shuffled = new ArrayList<>();
        for (int i = 0; i < n && idx < lines.size(); i++, idx++) {
            shuffled.add(lines.get(idx).trim());
        }
        while (idx < lines.size() && !lines.get(idx).trim().equalsIgnoreCase("original")) {
            idx++;
        }
        idx++;
        List<String> original = new ArrayList<>();
        for (int i = 0; i < n && idx < lines.size(); i++, idx++) {
            original.add(lines.get(idx).trim());
        }
        return new Object[]{n, shuffled, original};
    }

    static List<int[]> neighbors(int[] perm) {
        int n = perm.length;
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int[] seg = Arrays.copyOfRange(perm, i, j + 1);
                int[] rem = new int[n - seg.length];
                for (int k = 0, p = 0; k < n; k++) {
                    if (k < i || k > j) rem[p++] = perm[k];
                }
                for (int k = 0; k <= rem.length; k++) {
                    if (k == i) continue;
                    int[] newPerm = new int[n];
                    for (int p = 0; p < k; p++) newPerm[p] = rem[p];
                    for (int p = 0; p < seg.length; p++) newPerm[k + p] = seg[p];
                    for (int p = k; p < rem.length; p++) newPerm[p + seg.length] = rem[p];
                    res.add(newPerm);
                }
            }
        }
        return res;
    }

    static int minBlockMoves(int[] start, int[] target) {
        if (Arrays.equals(start, target)) return 0;
        Queue<int[]> q1 = new LinkedList<>(), q2 = new LinkedList<>();
        Map<String, Integer> d1 = new HashMap<>(), d2 = new HashMap<>();
        q1.add(start);
        q2.add(target);
        d1.put(Arrays.toString(start), 0);
        d2.put(Arrays.toString(target), 0);

        while (!q1.isEmpty() && !q2.isEmpty()) {
            Queue<int[]> q;
            Map<String, Integer> dcurr, dother;
            if (q1.size() <= q2.size()) {
                q = q1; dcurr = d1; dother = d2;
            } else {
                q = q2; dcurr = d2; dother = d1;
            }

            int size = q.size();
            for (int s = 0; s < size; s++) {
                int[] cur = q.poll();
                int curd = dcurr.get(Arrays.toString(cur));
                for (int[] nb : neighbors(cur)) {
                    String key = Arrays.toString(nb);
                    if (dcurr.containsKey(key)) continue;
                    if (dother.containsKey(key)) {
                        return curd + 1 + dother.get(key);
                    }
                    dcurr.put(key, curd + 1);
                    q.add(nb);
                }
            }
        }
        return start.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> lines = readAllLines(sc);
        Object[] parsed = parseInput(lines);
        int n = (int) parsed[0];
        List<String> shuffled = (List<String>) parsed[1];
        List<String> original = (List<String>) parsed[2];

        Map<String, Integer> pos = new HashMap<>();
        for (int i = 0; i < original.size(); i++) {
            pos.put(original.get(i), i);
        }

        int[] perm = new int[n];
        try {
            for (int i = 0; i < n; i++) {
                perm[i] = pos.get(shuffled.get(i));
            }
        } catch (Exception e) {
            System.out.println("0");
            return;
        }

        int[] target = new int[n];
        for (int i = 0; i < n; i++) target[i] = i;
        System.out.println(minBlockMoves(perm, target));
    }
}
