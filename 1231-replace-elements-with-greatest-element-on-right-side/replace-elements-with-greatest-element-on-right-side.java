class Solution {
    public int[] replaceElements(int[] arr) {
        int n=arr.length;
        int arr1[]=new int[n];
        int max=0;
        for(int i=n-1;i>=0;i--){
            arr1[i]=max;
            max=Math.max(max,arr[i]);
        }
        arr1[n-1]=-1;
    return arr1;
    }
}