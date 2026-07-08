import java.util.*;

public class RegionTranslator {

    public static Map<String, List<int[]>> build(String[][] board) {

        Map<String, List<int[]>> regions = new HashMap<>();
        int n = board.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                String color = board[i][j];
                if (color.equals(".")) continue;

                regions
                    .computeIfAbsent(color, k -> new ArrayList<>())
                    .add(new int[]{i, j});
            }
        }
        return regions;
    }
}
