class Solution {
    List<List<Integer>> answer = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        List<Integer> curr = new ArrayList<>();
        solve(1,n,k,curr);
        return answer;


        
        // some test cases not full fill
        // List<List<Integer>> ans = new ArrayList<>();
        // if(n == 1 && k == 1){
        //     List<Integer> curr = new ArrayList<>();
        //     curr.add(1);
        //     ans.add(curr);
        //     return ans;
        // }
        // int i = 1;
        // while(i < n){
        //     int j = i+1;
        //     while(j <= n){
        //         List<Integer> curr = new ArrayList<>();

        //         curr.add(i);
        //         curr.add(j);

        //         ans.add(curr);
        //         j++;
        //     }
        //     i++;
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