class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        ArrayList<Integer> ans=new ArrayList<>();
        
        int n=arr.length;
        
        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        
        for(int i:map.keySet()){
            if(map.get(i)>n/3){
                ans.add(i);
            }
        }
        
        Collections.sort(ans);
        return ans;
    }
}