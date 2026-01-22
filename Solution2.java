public class Solution2 {
    public int secondLargestElement(int[] nums) {
    int largestelement = nums[0];
    int slargestelement =-1; 
    for(int i=1;i<nums.length;i++){
        if(nums[i]>largestelement){
            slargestelement=largestelement;
            largestelement=nums[i];
        }
        else if(nums[i]<largestelement && nums[i]>slargestelement){
            slargestelement =nums[i];
        }
        
    }
    return slargestelement;
    }
}

