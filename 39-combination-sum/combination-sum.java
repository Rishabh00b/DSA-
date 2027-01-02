class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        int n=arr.length;
        List<List<Integer>> list=new ArrayList<>();
        ArrayList<Integer>temp=new ArrayList<>();
        int i=0;
        int sum=0;

        return solve(arr,n,i,target,list,temp,sum);
    }
    List<List<Integer>> solve(int[] arr,int n,int i,int t,List<List<Integer>> list, ArrayList<Integer> temp,int sum ){
            if(i==n){
                 if(sum==t) list.add(new ArrayList<>(temp));
            return list;
                    }
        solve(arr,n,i+1,t,list,temp,sum);

        if(sum+arr[i]<=t){
            temp.add(arr[i]);
            sum=sum+arr[i];
            solve(arr,n,i,t,list,temp,sum);
            temp.remove(temp.size()-1);
            sum=sum-arr[i];
        }
        return list;

    }
}