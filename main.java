import java.util.*;

public class main {
    List<List<Integer>> ans = new ArrayList<>();

    public  List<List<Integer>> permute(int[] nums) {
        helper(0,nums, new ArrayList<>());
        return ans;
    }

    public void helper(int idx, int[] nums, ArrayList<Integer> curr) {
        if (idx == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (curr.contains(nums[i])) continue;
            curr.add(nums[i]);
            helper(idx + 1, nums, curr);
            curr.remove(curr.size() - 1);
        }
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        main m = new main();
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = m.permute(nums);
        System.out.println(result);
    }
}