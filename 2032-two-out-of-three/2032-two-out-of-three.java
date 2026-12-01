class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        Set<Integer> res = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums1.length;i++){
            set.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++){
            if(set.contains(nums2[i])) res.add(nums2[i]);
            else set2.add(nums2[i]);
        }
        for(int i=0;i<nums3.length;i++){
            if(set.contains(nums3[i])) res.add(nums3[i]);
            else if(set2.contains(nums3[i])) res.add(nums3[i]);
        }
        for(int i:res){
            list.add(i);
        }
        return list;
    }
}