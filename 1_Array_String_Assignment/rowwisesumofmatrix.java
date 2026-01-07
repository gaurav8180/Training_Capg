public class rowwisesumofmatrix {
    public static void main(String[] args) {
        int matrix[][]={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        rowwisesumofmatrix(matrix);
    }

    static void rowwisesumofmatrix(int matrix[][]){
        for(int i=0;i<matrix.length;i++){
            int sum=0;
            for(int j=0;j<matrix[i].length;j++){
                sum+=matrix[i][j];
            }
            System.out.println("Sum of row "+i+"is:"+sum);
        }
}
}