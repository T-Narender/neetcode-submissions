class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();

        int startRow = 0, startCol = 0;
        int endRow = matrix.length-1;
        int endCol = matrix[0].length-1;

        while(startRow <= endRow && startCol <= endCol){
            for(int j=startRow; j<=endCol;j++){
                res.add(matrix[startRow][j]);
            }
            for(int i=startRow+1;i<=endRow;i++){
                res.add(matrix[i][endCol]);
            }

            if(startRow < endRow){
                for(int j=endCol-1;j>=startCol;j--){
                    res.add(matrix[endRow][j]);
                }
            }

            if(startCol < endCol){
                for(int i=endRow-1;i>startRow;i--){
                    res.add(matrix[i][startCol]);
                }
            }
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
        return res;
    }
}
