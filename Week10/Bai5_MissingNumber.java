import java.util.Scanner;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import java.util.Hashtable;

public class Bai5_MissingNumber {
  private static int[] cach2(String[] A, String[] B){
    Set<Integer> A_set = new HashSet<>();
    int[] B_arr = new int[B.length];

    for (int i = 0; i < A.length; i++) {
      A_set.add(Integer.parseInt(A[i]));
    }

    for (int i = 0; i < B.length; i++) {
      B_arr[i] = Integer.parseInt(B[i]);
    }

    List<Integer> list = new ArrayList<>();
    for (int i = 0; i < B.length; i++) {
      if (A_set.contains(B_arr[i])) list.add(B_arr[i]);
    }

    int[] result = list.toArray();
    Arrays.sort(result);

    return result;
  }

  public static int[] cach1(String[] A, String[] B){

    Hashtable<Integer, Integer> hashtable = new Hashtable<>();
    for (int i = 0; i < A.length; i++) {
      hashtable.put(Integer.parseInt(A[i]), 0);
    }

    for (int i = 0; i < B.length; i++) {
      hashtable.computeIfAbsent(Integer.parseInt(B[i]), (k, OVal) -> Oval + 1);
    }

    List<Integer> result = new ArrayList<>();
    for (Map.Entry<Integer, Integer> entry : hashtable.entrySet()) {
      if (Integer.valueOf(0).equals(entry.getValue())) {
          result.add(entry.getKey());
      }
    }

    int[] final_res = result.toArray();
    Arrays.sort(final_res);

    return final_res;
  } 
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    String[] A = sc.nextLine().trim().split(" ");
    String[] B = sc.nextLine().trim().split(" ");
  }
}
