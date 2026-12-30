class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        if(arr.length < k){
            return "";
        }
        for(String val : arr){
            map.put(val,map.getOrDefault(val,0)+1);
        }

        for(String val: arr){
            if(map.get(val)==1){
                k--;

                if(k == 0){
                    return val;
                }
            }
        }
        return "";
    }
}