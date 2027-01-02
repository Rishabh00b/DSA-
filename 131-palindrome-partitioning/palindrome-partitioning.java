class Solution {
    public List<List<String>> partition(String s) {
        int n=s.length();
        ArrayList<String>temp=new ArrayList<>();
        List<List<String>>list=new ArrayList<>();
        int start=0;

       return  solve(list,temp,s,n,start);

        
    }
    List<List<String>> solve(List<List<String>> list, ArrayList<String> temp,String s,int n,int start){
        if (start == s.length()) {
            list.add(new ArrayList<>(temp));
            return list;
                            }
    for(int j=start;j<n;j++){
        String c= s.substring(start, j+1);

        if(ispalindrome(c,0,c.length()-1)){
        temp.add(c);
        solve(list,temp,s,n,j+1);
        temp.remove(temp.size()-1);
        }

    }
    return list;

    }
    boolean ispalindrome(String c,int low,int high){
        int length=high-low+1;
        if(length==0 || length==1) return true;
        if(c.charAt(low)!=c.charAt(high)) return false;
        return ispalindrome(c,low+1,high-1);

    }
}