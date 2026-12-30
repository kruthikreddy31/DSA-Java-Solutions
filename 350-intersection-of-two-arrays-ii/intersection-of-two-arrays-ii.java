class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer,Integer> map = new HashMap<>();

        int i = 0, j = 0;

        for(i = 0; i < nums1.length; i++) {
            map.put(nums1[i], map.getOrDefault(nums1[i], 0) + 1);
        }

        int a[] = new int[Math.min(nums1.length, nums2.length)];

        for(i = 0; i < nums2.length; i++) {

            if(map.containsKey(nums2[i]) && map.get(nums2[i])>0) {
                a[j] = nums2[i];
                j++;
                map.put(nums2[i],map.get(nums2[i])-1);
            }
        }

        return Arrays.copyOf(a, j);
    }
}