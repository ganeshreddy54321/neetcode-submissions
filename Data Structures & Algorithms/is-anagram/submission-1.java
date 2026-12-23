class Solution {
    public boolean isAnagram(String s, String t) {

        //method-1
        // int l1=s.length();
        // int l2=t.length();
        // if(l1!=l2)return false;

        // int freq[]=new int[26];
        // for(int i=0; i<l1; i++){
        //     freq[s.charAt(i)-'a']++;
        //     freq[t.charAt(i)-'a']--;
        // }

        // for(int i=0; i<26; i++){
        //     if(freq[i] !=0)return false;
        // }

        // return true;

        //method 2

        char[] arr1=s.toCharArray();
        char[] arr2=t.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1,arr2))return true;
        return false;

    }
}
