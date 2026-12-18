class Solution {
    public int maxDistToClosest(int[] seats) {
        int pz =-1,sz=-1,zero = 0,max_z = -1;
        for(int i =0;i<seats.length;i++){
            if(seats[i]==0){
                zero++;
            }else{
                if(pz==-1){
                    pz = zero;
                }else{
                    max_z = Math.max(max_z,zero);
                }
                zero =0;
            }
        }
        sz = zero;
        return Math.max(Math.max(pz,sz),(max_z+1)/2);
    }
}