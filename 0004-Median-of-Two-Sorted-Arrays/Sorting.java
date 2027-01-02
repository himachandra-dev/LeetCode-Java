import java.util.Arrays;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int[] result = new int[n+m];

        for(int i = 0; i < nums1.length; i++){
            result[i] = nums1[i];
        }

        for(int j = 0; j < nums2.length; j++){
            result[n+j] = nums2[j];
        }

        Arrays.sort(result);
        int len = result.length;
        double req;

        if (len % 2 == 0){
            req = (result[len/2] + result[len/2-1])/2.0;
        }
        else{
            req = result[len/2];
        }

        return req;
    }
}