class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        helper(candidates,target,0,new ArrayList<>());
        return res;
    }

    void helper(int[] a,int t,int idx,List<Integer> list){
        if(t==0){
            res.add(new ArrayList<>(list));
            return;
        }

        if(idx==a.length || t<0) return;

        list.add(a[idx]);
        helper(a,t-a[idx],idx,list);
        list.remove(list.size()-1);

        helper(a,t,idx+1,list);
    }
}