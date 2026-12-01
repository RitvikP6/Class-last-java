
import java.util.*;

public class act {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        helper(nums, visited, new ArrayList<>(), ans);

        return ans;
    }

    public void helper(int[] nums, boolean[] visited,
                       List<Integer> curr,
                       List<List<Integer>> ans) {

        // Base case
        if (curr.size() == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        // Try every element
        for (int i = 0; i < nums.length; i++) {

            if (visited[i]) continue;

            // Choose
            visited[i] = true;
            curr.add(nums[i]);

            // Explore
            helper(nums, visited, curr, ans);

            // Backtrack
            curr.remove(curr.size() - 1);
            visited[i] = false;
        }
    }

    public static void main(String[] args) {

        act m = new act();

        int[] nums = {2, 2, 3};

        List<List<Integer>> result = m.permute(nums);

        System.out.println(result);
    }
}
