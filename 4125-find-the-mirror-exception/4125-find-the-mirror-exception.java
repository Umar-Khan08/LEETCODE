class Solution {
    public int findMirrorException(int[] nums) {
        int ans = -1;
        boolean found = false;
        for(int i = 0; i < nums.length; i++){
            found = false;
            int temp = nums[i];
            int rev = 0;
            int rem = 0;
            while(temp != 0){
                rem = temp % 10;
                rev = (rev * 10) + rem;
                temp /= 10;
            }
            for(int j = 0; j < nums.length; j++){
                if(rev == nums[j]){
                    found = true;
                    break;
                }
            }
            if(!found) ans = nums[i];
        }
        return ans;
    }
}