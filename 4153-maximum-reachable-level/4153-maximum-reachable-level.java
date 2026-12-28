class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<100  && t>0){
            if(x<70 && t>=fastRate){
                x++;
                t-=fastRate;
            }else if(x>=70 && t>=slowRate){
                x++;
                t-=slowRate;
            }else{
                break;
            }
        }
        return x;
    }
}