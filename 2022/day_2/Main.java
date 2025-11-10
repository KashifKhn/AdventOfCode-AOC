import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class Main {
  public static void main(String[] args) throws IOException {
    usingAllReader();
  }

  /*
   * opponet, mustplay
   * A , X -> Rock = 1
   * B , Y -> Paper = 2
   * C , Z -> Scissors = 3
   *
   * loss = 0
   * draw = 3
   * win = 6
   * e.g. input
   *
   * win condition
   * C,X
   * B,Z
   * A,Y
   *
   * loss condition
   * A,Z
   * B,X
   * C,Y
   *
   *
   * loss condition
   * A,X
   * B,Y
   * C,Z
   *
   * part two rules
   *
   * X = loss
   * Y = draw
   * Z = win
   */

  static Map<String, Integer> scoreMap = Map.of(
      "A", 1,
      "B", 2,
      "C", 3,
      "X", 1,
      "Y", 2,
      "Z", 3,
      "win", 6,
      "draw", 3,
      "loss", 0);

  static Map<String, String> mapForWin = Map.of(
      "C", "X",
      "B", "Z",
      "A", "Y");

  static Map<String, String> mapForLoss = Map.of(
      "A", "Z",
      "B", "X",
      "C", "Y");

  static Map<String, String> mapForDraw = Map.of(
      "A", "X",
      "B", "Y",
      "C", "Z");

  private static boolean isDraw(String oppoent, String our) {
    if (oppoent.equals("A") && our.equals("X")) {
      return true;
    }
    if (oppoent.equals("B") && our.equals("Y")) {
      return true;
    }
    if (oppoent.equals("C") && our.equals("Z")) {
      return true;
    }
    return false;
  }

  private static boolean isWin(String oppoent, String our) {
    if (oppoent.equals("A") && our.equals("Y")) {
      return true;
    }
    if (oppoent.equals("B") && our.equals("Z")) {
      return true;
    }
    if (oppoent.equals("C") && our.equals("X")) {
      return true;
    }
    return false;
  }

  private static String chooseMine(String oppoent, String our) {
    if (our.equals("X")) {
      return mapForLoss.get(oppoent);
    }
    if (our.equals("Y")) {
      return mapForDraw.get(oppoent);
    }
    if (our.equals("Z")) {
      return mapForWin.get(oppoent);
    }
    return "";
  }

  private static void usingAllReader() throws IOException {
    List<String> lines = Files.readAllLines(Paths.get("./input.txt"));

    int totalScore = 0;
    for (String line : lines) {
      String[] shoots = line.split(" ");
      String myShoot = chooseMine(shoots[0], shoots[1]);
      if (isWin(shoots[0], myShoot)) {
        totalScore += 6;
        totalScore += scoreMap.get(myShoot);
      } else if (isDraw(shoots[0], myShoot)) {
        totalScore += 3;
        totalScore += scoreMap.get(myShoot);
      } else {
        totalScore += scoreMap.get(myShoot);
      }
    }
    System.out.println("Score: " + totalScore);
  }
}
