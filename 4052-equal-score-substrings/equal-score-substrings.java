class Solution {
    public boolean scoreBalance(String s) {
        int sum =0;
        int id =0;
        int k =s.length();
        int arr[] = new int[k];
        for(char c :s.toCharArray()){
            int n = (c - 'a') + 1;        
            arr[id++] = n;
        }
        int p[] = new int[k];
        int s1[] = new int[k];
        p[0] = arr[0];
        s1[k-1] = arr[k-1];
        for(int i =1;i<k;i++){
            p[i] = p[i-1] + arr[i];
        }
        for(int j=k-2;j>=0;j--){
            s1[j] = s1[j+1] + arr[j] ;
        }
        for(int i=0;i<k-1;i++){
            if(p[i]==s1[i+1]){
                return true;
            }
        }
        return false;
        
    }
}