class Solution {
    List<List<Integer>> list;
    public List<List<Integer>> subsets(int[] nums) {
        list = new ArrayList<>();
        dfs(nums, 0, new ArrayList<Integer>());
        return list;
    }
    private void dfs(int[] nums,int i, List<Integer> curr){
        list.add(new ArrayList<>(curr));
        for(int j=i; j< nums.length; j++){
            curr.add(nums[j]); 
            dfs(nums,j+1,curr);
            curr.remove(curr.size()-1);
        }
    }
}
