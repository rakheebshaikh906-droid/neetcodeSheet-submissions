class Solution {
    public boolean isAnagram(String s, String t) {
        int a=s.length();
        int b=t.length();

        if(a!=b){
            return false;
        }
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            Character f = s.charAt(i);
            Character si = t.charAt(i);
            map.put(f,map.getOrDefault(f,0)+1);
            map.put(si,map.getOrDefault(si,0)-1);

        }
        for(int i : map.values()){
            if(i!=0){
                return false;
            }
        }
        return true;
    }
}
