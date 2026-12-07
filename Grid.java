import java.util.*;
public class Grid {
    public List<Integer> question(List<List<Integer>> grid, List<Integer> queries) {
        List<Integer> result = new ArrayList<>();
        int len = grid.size();
        for (int n: queries) {
            int num = Integer.MAX_VALUE;
            for (int i=0; i<len; i++) {
                List<Integer> nums = grid.get(i);
                for (int j=0; j<nums.size(); j++) {
                    int val = nums.get(j);
                    if (val >= n && val < num) {
                        num = val;
                    }
                }
            }
            if (num == Integer.MAX_VALUE) {
                num = -1;
            }
            result.add(num);
        }
        return result;
    }
    public static void main(String[] args) {
        List<List<Integer>> grid = new ArrayList<>();
      
        grid.add(new ArrayList<>(Arrays.asList(2, 4)));
        grid.add(new ArrayList<>(Arrays.asList(2, 3, 4, 9)));
        grid.add(new ArrayList<>(Arrays.asList(9, 15, 21, 40)));
        grid.add(new ArrayList<>(Arrays.asList(7, 4, 19)));
        System.out.println(grid);

        List<Integer> q = new ArrayList<>(Arrays.asList(9, 10, 1, 41, 20));
        System.out.println(q);

        Grid new_question = new Grid();
        List<Integer> output = new_question.question(grid, q);

        System.out.println(output);

    }
}
