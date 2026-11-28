class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character,Integer> smap = new HashMap<>();
        HashMap<Character,Integer> tmap = new HashMap<>();

        for(int i=0;i<s.length();i+=1){
            char ch = s.charAt(i);
            smap.put(ch,smap.getOrDefault(ch,0)+1);
        }
         for(int j=0;j<t.length();j+=1){
            char sh = t.charAt(j);
            tmap.put(sh,tmap.getOrDefault(sh,0)+1);
        }

       return smap.equals(tmap);
    }
}