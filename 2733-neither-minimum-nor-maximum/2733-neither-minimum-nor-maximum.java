class Solution {
    public int findNonMinOrMax(int[] nums) {
        int min = Arrays.stream(nums).min().orElseThrow();
int max = Arrays.stream(nums).max().orElseThrow();
boolean hasOther = Arrays.stream(nums)
                         .anyMatch(n -> n != min && n != max);
                          int other = -1;
for (int n : nums) {
  if (n != min && n != max) {
    other = n;
    break;  
  }
  
} return other;
}}
