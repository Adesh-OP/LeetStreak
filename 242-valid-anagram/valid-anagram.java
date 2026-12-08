class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        return false;
        char[] ar=s.toCharArray();
        char[] arr=t.toCharArray();
        Arrays.sort(ar);
        Arrays.sort(arr);
        for(int i=0;i<ar.length;i++)
        {
            if(ar[i]!=arr[i])
            return false;
        }
        return true;
    }
}