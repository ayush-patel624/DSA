class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] a,int target) {
        Arrays.sort(a);
        helper(a,target,0,new ArrayList<>());
        return res;
    }

    void helper(int[] a,int t,int idx,ArrayList<Integer> list){
        if(t==0){
            res.add(new ArrayList<>(list));
            return;
        }

        if(idx==a.length || t<0) return;

        list.add(a[idx]);
        helper(a,t-a[idx],idx+1,list);
        list.remove(list.size()-1);

        int i=idx;
        while(i+1<a.length && a[i]==a[i+1]) i++;

        helper(a,t,i+1,list);
    }
}