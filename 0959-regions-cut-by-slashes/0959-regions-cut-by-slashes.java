class Solution {
    public int regionsBySlashes(String[] grid) {
        int n = grid.length;
        int size = n*3;
        int matrix[][] = new int [size][size];

        for(int i = 0; i<n ; i++){
            for(int j =0; j<n; j++){
                char ch = grid[i].charAt(j);

                if(ch=='/'){
                    matrix[i*3][j*3+2]=1;
                    matrix[i*3 +1][j*3+1]=1;
                    matrix[i*3+2][j*3]=1;

                }
                if(ch=='\\'){
                    matrix[i*3][j*3]=1;
                    matrix[i*3 +1][j*3+1]=1;
                    matrix[i*3+2][j*3+2]=1;
                }
            }
        }
            int count = 0;
            for(int i = 0; i<matrix.length; i++){
                for(int j = 0; j<matrix[0].length ; j++){
                    if(matrix[i][j]==0){
                        dfs(matrix, i,  j);
                        count++;
                    }
                }
            }
            return count;
        
        
        
    }
    public void dfs(int matrix[][] , int row , int col){

        if(row <0 || row>= matrix.length || col<0 || col>=matrix[0].length || matrix[row][col]!=0){
            return ;
        }
        matrix[row][col]= 5;

        dfs(matrix , row-1 , col);

        dfs(matrix , row+1 , col);

        dfs(matrix, row , col-1);

        dfs(matrix , row , col+1);
    }
}