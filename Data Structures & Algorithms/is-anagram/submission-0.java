class Solution {
    public boolean isAnagram(String s, String t) {
        int S=s.length();
        int T=t.length();
        if(S!=T)
        return false;
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();
        Arrays.sort(arr1); 
        Arrays.sort(arr2);
        return Arrays.equals(arr1,arr2);
    }
}
