import java.io.File;
import java.io.PrintWriter;
import java.util.*;

class Solution {

    char[][] mat;
    int[][] diag;
    int[] row_obstacle;
    int[] col_obstacle;
    Map<String, List<int[]>> hs;
    List<String> colors;
    boolean found;

    public Solution(int n) {
        mat = new char[n][n];
        diag = new int[n][n];
        row_obstacle = new int[n];
        col_obstacle = new int[n];
        hs = new HashMap<>();
        found = false;

        for (int i = 0; i < mat.length; ++i) {
            for (int j = 0; j < mat[0].length; ++j) {
                mat[i][j] = ' ';
            }
        }
    }
    
    public void sort_colors() {
        colors = new ArrayList<>(hs.keySet());
        colors.sort((c1, c2) ->
                Integer.compare(hs.get(c1).size(), hs.get(c2).size())
        );
    }

    public void init_hs(String s, List<int[]> co_ordinates) {
        hs.put(s, new ArrayList<>(co_ordinates));
    }

    public void dfs(int curr) {

        if (found) return;

        if (curr == colors.size()) {
            found = true;
            return;
        }

        int i, j;
        String cl = colors.get(curr);

        for (int[] p : hs.get(cl)) {
            i = p[0];
            j = p[1];

            if (diag[i][j] == 0 && row_obstacle[i] == 0 && col_obstacle[j] == 0) {

                mat[i][j] = 'Q';
                diag[i][j]++;

                if(i + 1 < mat.length && j + 1 < mat[0].length) diag[i + 1][j + 1]++;
                if(i + 1 < mat.length && j - 1 >= 0) diag[i + 1][j - 1]++;
                if(i - 1 >= 0 && j - 1 >= 0) diag[i - 1][j - 1]++;
                if(i - 1 >= 0 && j + 1 < mat[0].length) diag[i - 1][j + 1]++;

                row_obstacle[i] = 1;
                col_obstacle[j] = 1;

                dfs(curr + 1);

                if (!found) {

                    mat[i][j] = ' ';
                    diag[i][j]--;

                    if(i + 1 < mat.length && j + 1 < mat[0].length) diag[i + 1][j + 1]--;
                    if(i + 1 < mat.length && j - 1 >= 0) diag[i + 1][j - 1]--;
                    if(i - 1 >= 0 && j - 1 >= 0) diag[i - 1][j - 1]--;
                    if(i - 1 >= 0 && j + 1 < mat[0].length) diag[i - 1][j + 1]--;

                    row_obstacle[i] = 0;
                    col_obstacle[j] = 0;
                }
            }
        }
    }

    public void write_solution() throws Exception {

        PrintWriter pw = new PrintWriter(new File("solution.txt"));

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {

                if (mat[i][j] == 'Q') {
                    pw.println(i + " " + j);
                }

            }
        }

        pw.close();
    }
    
    public void print_matrix() {
        for (int i = 0; i < mat.length; ++i) {
            for (int j = 0; j < mat[0].length; ++j) {
                System.out.print("[" + mat[i][j] + "]");
            }
            System.out.println();
        }
    }
}

public class code {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(new File("input.txt"));

        int n = sc.nextInt();

        Solution s = new Solution(n);

        int r = sc.nextInt();

        int x, y;
        String color = "";

        sc.nextLine();

        for (int i = 0; i < r; ++i) {

            color = sc.nextLine().trim();

            if (color.isEmpty()) {
                i--;
                continue;
            }

            List<int[]> l = new ArrayList<>();

            color = sc.nextLine().trim();

            String[] nums = color.split("\\s+");
            
            for (int k = 0; k < nums.length; k += 2) {
                x = Integer.parseInt(nums[k]);
                y = Integer.parseInt(nums[k + 1]);

                l.add(new int[]{x, y});
            }

            s.init_hs(color, l);
        }

        s.sort_colors();
        s.dfs(0);
        //s.print_matrix();
        System.out.println("\n\nRun the VISUALIZE html file to get the output\n\n");
        s.write_solution();
    }
}