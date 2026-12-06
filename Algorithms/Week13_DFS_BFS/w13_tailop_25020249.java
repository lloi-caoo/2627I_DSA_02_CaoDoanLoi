package Week13_DFS_BFS;
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class w13_tailop_25020249 {
    /*
     * Complete the 'connectedCell' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY matrix as parameter.
     */
    private static int dfs(List<List<Integer>> matrix, boolean[][] visited,
                           int row, int col) {
        int rows = matrix.size();
        int cols = matrix.get(0).size();

        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return 0;
        }

        if (visited[row][col] || matrix.get(row).get(col) == 0) {
            return 0;
        }

        visited[row][col] = true;
        int size = 1;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }
                size += dfs(matrix, visited, row + dr, col + dc);
            }
        }

        return size;
    }
    public static int connectedCell(List<List<Integer>> matrix) {
        // Write your code here
        int rows = matrix.size();
        int cols = matrix.get(0).size();
        boolean[][] visited = new boolean[rows][cols];
        int maxSize = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (matrix.get(row).get(col) == 1 && !visited[row][col]) {
                    int size = dfs(matrix, visited, row, col);
                    maxSize = Math.max(maxSize, size);
                }
            }
        }

        return maxSize;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                        Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = w13_tailop_25020249.connectedCell(matrix);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

