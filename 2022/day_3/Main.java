import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
  public static void main(String[] args) throws IOException {

    usingAllReader();
  }

  /*
   * a-z = 1 -26
   * A-Z = 27 - 52
   *
   *
   */

  private static int getPriority(char ch) {
    if (ch >= 65 && ch <= 90) {
      return ch - 64 + 26;
    } else if (ch >= 97 && ch <= 122) {
      return ch - 96;
    }
    return -1;
  }

  // private static void usingAllReader() throws IOException {
  // List<String> lines = Files.readAllLines(Paths.get("./input.txt"));
  // int total = 0;
  // for (String line : lines) {
  // String part1 = line.substring(0, line.length() / 2);
  // String part2 = line.substring(line.length() / 2, line.length());
  // char ch = getTheSameChar(part1, part2);
  // int proCh = getPriority(ch);
  // total += proCh;
  // }
  //
  // System.out.println("Toal is: " + total);
  // }
  private static void usingAllReader() throws IOException {
    List<String> lines = Files.readAllLines(Paths.get("./input.txt"));
    int total = 0;
    List<String> groupOfThree = new ArrayList<>();

    for (String line : lines) {
      if (groupOfThree.size() < 2) {
        groupOfThree.add(line);
      } else {
        groupOfThree.add(line);

        char groupBadge = findTheGroup(groupOfThree.get(0), groupOfThree.get(1), groupOfThree.get(2));

        int groupBadgePriority = getPriority(groupBadge);

        total += groupBadgePriority;

        groupOfThree.clear();
      }
    }

    System.out.println("Toal is: " + total);
  }

  private static char getTheSameChar(String part1, String part2) {
    Set<Character> set = new HashSet<>();
    for (int i = 0; i < part1.length(); i++) {
      set.add(part1.charAt(i));
    }
    for (int i = 0; i < part2.length(); i++) {
      if (set.contains(part2.charAt(i))) {
        return part2.charAt(i);
      }
    }
    return ' ';
  }

  private static char findTheGroup(String part1, String part2, String part3) {
    Set<Character> setPart1 = new HashSet<>();
    for (int i = 0; i < part1.length(); i++) {
      setPart1.add(part1.charAt(i));
    }

    Set<Character> setPart2 = new HashSet<>();
    for (int i = 0; i < part2.length(); i++) {
      setPart2.add(part2.charAt(i));
    }

    Set<Character> setPart3 = new HashSet<>();
    for (int i = 0; i < part3.length(); i++) {
      setPart3.add(part3.charAt(i));
    }

    Set<Character> common = new HashSet<>(setPart1);

    common.retainAll(setPart2);
    common.retainAll(setPart3);

    return common.iterator().next();
  }
}
