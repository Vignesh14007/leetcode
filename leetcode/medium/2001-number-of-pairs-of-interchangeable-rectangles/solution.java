class Solution {
    public long interchangeableRectangles(int[][] rectangles) {
        // int n = rectangles.length;
        // long p=0;
        // for(int i=0;i<n;i++){
        //     double ri= (double) rectangles[i][0] / rectangles[i][1];
        //     for(int j=i+1;j<n;j++){
        //         double rj = (double) rectangles[j][0] / rectangles[j][1];
        //         if(ri == rj) p++;
        //     }
        // }
        // return p;


        Map<Double,Integer> mp =new HashMap<>();

        long res = 0;

        for(var i : rectangles){
            Double ratio = (double) i[0] / i[1];

            if(mp.containsKey(ratio)){
                res += mp.get(ratio);
                mp.put(ratio,mp.get(ratio)+1);
            }
            else{
                mp.put(ratio,1);
            }

        }
        return res;
    }

}