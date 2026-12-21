class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] arr = new char[n][n];
        for(int i = 0;i<n;i++){
            Arrays.fill(arr[i],'.');
        }
        solve(0,ans,new ArrayList<String>(),n,arr);
        return ans;
    }
        static void solve(int j,List<List<String>> ans,List<String> list,int n,char[][] arr){
            if(j == n){
                ans.add(convertList(arr));
                return;
            }
            for(int i = 0;i<n;i++){
                if(isPossible(j,i,arr,n)){
                    arr[j][i] = 'Q';
                    solve(j+1,ans,list,n,arr);
                    arr[j][i] = '.';
                }
            }
        }
        static List<String> convertList(char[][] arr){
            List<String> list = new ArrayList<>();
            for(char[] x: arr){
                list.add(String.valueOf(x));
            }
            return list;
        }
        static boolean isPossible(int i,int j,char[][] arr,int n){
            if(arr[i][j] == '.'){
                if(left(i,j-1,arr,n) && right(i,j+1,arr,n) && up(i-1,j,arr,n) && down(i+1,j,arr,n) && leftUpDiagonal(i-1,j-1,arr,n) && rightUpDiagonal(i-1,j+1,arr,n) && leftDownDiagonal(i+1,j-1,arr,n) && rightDownDiagonal(i+1,j+1,arr,n)){
                    return true;
                }
            }
            return false;
        }
        static boolean left(int i,int j,char[][] arr,int n){
            while(j >= 0){
                if(arr[i][j] == 'Q'){
                    return false;
                }
                j--;
            }
            return true;
        }
        static boolean right(int i,int j,char[][] arr,int n){
            while(j < n){
                if(arr[i][j] == 'Q'){
                    return false;
                }
                j++;
            }
            return true;
        }
        static boolean up(int i,int j,char[][] arr,int n){
            while(i >= 0){
                if(arr[i][j] == 'Q'){
                    return false;
                }
                i--;
            }
            return true;
        }
        static boolean down(int i,int j,char[][] arr,int n){
            while(i<n){
                if(arr[i][j] == 'Q'){
                    return false;
                }
                i++;
            }
            return true;
        }
        static boolean leftUpDiagonal(int i,int j,char[][] arr,int n){
            while(i >= 0 && j >= 0){
                if(arr[i][j] == 'Q'){
                    return false;
                }
                i--;
                j--;
            }
            return true;
        }
        static boolean rightUpDiagonal(int i,int j,char[][] arr,int n){
            while(i >= 0 && j < n){
                if(arr[i][j] == 'Q'){
                    return false;
                }
                i--;
                j++;
            }
            return true;
        }
        static boolean leftDownDiagonal(int i,int j,char[][] arr,int n){
            while(i < n && j >= 0){
                if(arr[i][j] == 'Q'){
                    return false;
                }
                i++;
                j--;
            }
            return true;
        }
        static boolean rightDownDiagonal(int i,int j,char[][] arr,int n){
            while(i < n && j < n){
                if(arr[i][j] == 'Q'){
                    return false;
                }
                i++;
                j++;
            }
            return true;
        }
    
}
