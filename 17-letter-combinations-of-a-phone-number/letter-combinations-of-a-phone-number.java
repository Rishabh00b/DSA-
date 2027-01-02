class Solution {
    public List<String> letterCombinations(String digits) {
        StringBuilder temp=new StringBuilder();
        ArrayList<String>list=new ArrayList();
        HashMap<Character,String>hm=new HashMap<>();
        int n=digits.length();

        hm.put('2',"abc");
        hm.put('3',"def");
        hm.put('4',"ghi");
        hm.put('5',"jkl");
        hm.put('6',"mno");

        hm.put('7',"pqrs");
        hm.put('8',"tuv");
        hm.put('9',"wxyz");
        
       return solve(digits,n,temp,list,hm,0);
        



    }
    List<String> solve(String digits,int n, StringBuilder temp, List<String> list, HashMap<Character,String>hm,int i ){
        if (i==n){
            list.add(temp.toString());
            return list;
        }
        String c= hm.get(digits.charAt(i));
        for(int j=0;j<c.length();j++){
            temp.append(c.charAt(j));
            solve(digits,n,temp,list,hm,i+1);
            temp.deleteCharAt(temp.length() - 1);
        }
        return list;
    }
}