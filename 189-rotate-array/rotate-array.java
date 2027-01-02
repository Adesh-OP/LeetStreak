class Solution {
    public void rotate(int[] nums, int k) {
        k=k%nums.length;
        int l=nums.length;
        reverse(nums,0,l-k-1);
        reverse(nums,l-k,l-1);
        reverse(nums,0,l-1);
    }
    public void reverse(int[] arr, int i, int j)
    {
        while(i<j)
        {
            int x=arr[i];
            arr[i]=arr[j];
            arr[j]=x;
            i++;
            j--;
        }
    }
}