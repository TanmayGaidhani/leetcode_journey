class Solution {
    List<List<Integer>> answer = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        List<Integer> curr = new ArrayList<>();
        solve(1,n,k,curr);
        return answer;

        // two loop  not give proper answer
        // List<List<Integer>> ans = new ArrayList<>();

        // for (int i = 1; i <= n; i++) {
        //     for (int j = i + 1; j <= n; j++) {

        //         List<Integer> curr = new ArrayList<>();

        //         curr.add(i);
        //         curr.add(j);

        //         ans.add(curr);
        //     }
        // }

        // return ans;

    }
    public void solve(int start,int n,int k,List<Integer> curr){
        if(curr.size() == k){
            answer.add(new ArrayList<>(curr));
        }
        for(int i = start;i<=n;i++){
            curr.add(i);
            solve(i+1,n,k,curr);
            curr.remove(curr.size()-1);
        }
    }
}