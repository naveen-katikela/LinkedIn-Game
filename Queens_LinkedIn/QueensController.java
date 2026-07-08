import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin
public class QueensController {

    @PostMapping("/solve")
    public char[][] solve(@RequestBody String[][] board) {

        int n = board.length;
        Map<String, List<int[]>> regions = RegionTranslator.build(board);

        Solution solver = new Solution(n);

        for (var e : regions.entrySet())
            solver.init_hs(e.getKey(), e.getValue());

        solver.sort_colors();
        solver.dfs(0);

        return solver.mat;
    }
}
