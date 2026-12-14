class Solution {
    public int minimumDeletions(int[] arr) {
        if(arr.length==1)
        return 1;
        int max=arr[0];
        int min=arr[0];
        int maxa=0,mina=0;
        int a,b,c;
        for(int i=1;i<arr.length;i++)
        {
            if(max<arr[i])
            {
                max=arr[i];
                maxa=i;
            }
            if(min>arr[i])
            {
                min=arr[i];
                mina=i;
            }
        }
        if(maxa>mina)
        {
            a=maxa+1;
            b=arr.length-mina;
            c=(mina+1)+(arr.length-maxa);
        }
        else
        {
            a=mina+1;
            b=arr.length-maxa;
            c=(maxa+1)+(arr.length-mina);
        }
        int ans=Math.min(a,Math.min(b,c));
        return ans;
    }
}