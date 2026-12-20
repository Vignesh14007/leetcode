class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s = new HashSet<>();

        for(int i : nums){
            s.add(i);
        }
        int ml=0;
        for(int b : s){
            if(!s.contains(b-1)){
                int cn = b;
                int cl = 1;
                while(s.contains(cn+1)){
                    cn++;
                    cl++;
                }

                ml=Math.max(ml,cl);
            }
        }
        return ml;
    }
}