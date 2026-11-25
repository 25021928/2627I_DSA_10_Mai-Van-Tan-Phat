import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Bai4_Paris {

  private static int countK(int k, Set<Integer> set) {
    int count = 0;
    for (Integer integer : set) {
      if (set.contains(integer + k)) count ++;
    }

    return count;
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int k = sc.nextInt();
    sc.nextLine();

    String[] input = sc.nextLine().trim().split(" ");
    Set<Integer> num_set = new HashSet<>();
    for (int i = 0; i < input.length; i++) {
      num_set.add(Integer.parseInt(input[i]));
    }

    System.out.println(countK(k, num_set));
  }
}
