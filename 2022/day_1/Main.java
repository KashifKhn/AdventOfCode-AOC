import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Main {
  public static void main(String[] args) throws IOException {
    // usingBufferReader();
    usingReadAllLines();
  }

  private static void usingBufferReader() throws IOException {
    try (BufferedReader reader = new BufferedReader(new FileReader("./input.txt"))) {
      String line;
      int current = 0;
      int[] topThree = new int[3];
      while ((line = reader.readLine()) != null) {
        if (line.isEmpty()) {
          if (current > topThree[0]) {
            topThree[1] = topThree[0];
            topThree[0] = current;
          } else if (current > topThree[1]) {
            topThree[2] = topThree[1];
            topThree[1] = current;
          } else if (current > topThree[2]) {
            topThree[2] = current;
          }
          current = 0;
        } else {
          current += Integer.parseInt(line);
        }
      }

      if (current > topThree[0]) {
        topThree[1] = topThree[0];
        topThree[0] = current;
      } else if (current > topThree[1]) {
        topThree[2] = topThree[1];
        topThree[1] = current;
      } else if (current > topThree[2]) {
        topThree[2] = current;
      }

      int sum = topThree[0] + topThree[1] + topThree[2];

      System.out.println("Ans is: " + sum);

    }
  }

  private static void usingReadAllLines() throws IOException {
    List<String> lines = Files.readAllLines(Paths.get("./input.txt"));
    PriorityQueue<Integer> pq = new PriorityQueue<>(3);
    int current = 0;
    for (String line : lines) {
      if (line.isEmpty()) {
        pq.add(current);
        if (pq.size() > 3) {
          pq.poll();
        }
        current = 0;
      } else {
        current += Integer.parseInt(line);
      }
    }
    pq.add(current);
    if (pq.size() > 3) {
      pq.poll();
    }
    System.out.println("Ans is: " + pq.stream().mapToInt(Integer::intValue).sum());
  }
}
