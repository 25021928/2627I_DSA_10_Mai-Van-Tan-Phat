import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class CollectedCell {
  private static int sum_cell = 0;
  private static List<Integer> results = new ArrayList<>();

  private static void start(int[][] grid) {
    for (int i = 0; i < grid.length; i++) {
      for (int j = 0; j < grid[0].length; j++) {
        if (grid[i][j] == 1) {
          visit(i, j, grid) ;
          results.add(sum_cell);
          sum_cell = 0;
        }
      }
    }
  }

  private static void visit(int i, int j, int[][] grid) {
    if (i < 0 || j < 0) return;
    if (i == grid.length || j == grid[0].length) return;

    if (grid[i][j] == 0) return;

    sum_cell++;
    grid[i][j] = 0;
    int[] row = {i - 1, i - 1, i, i + 1, i + 1};
    int[] col = {j, j + 1, j + 1, j + 1, j};

    for (int c = 0; c < 5; c++) {
      visit(row[c], col[c], grid);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int row_num = sc.nextInt();
    sc.nextLine();
    int col_num = sc.nextInt();
    sc.nextLine();
    int[][] grid = new int[row_num][col_num];

    for (int i = 0; i < row_num; i++) {
      String[] line = sc.nextLine().trim().split(" ");
      int[] num_line = new int[col_num];
      for (int t = 0; t < col_num; t++) {
        num_line[t] = Integer.parseInt(line[t]);
      }

      grid[i] = num_line;
    }

    start(grid);

    int max = 0;
    for (Integer inte : results) {
      if (inte > max) max = inte;
    }

    System.out.println(max);
  }
}
