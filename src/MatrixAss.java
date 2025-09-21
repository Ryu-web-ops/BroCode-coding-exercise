public class MatrixAss {
    public void matrix(){

        int [][] matrix = {
                {12, 45,  67,  23,  89},
                {34,  56,  78,  12,  90},
                {11,  22,  33, 44,  55},
                {99,  88,  77,  66,  55},
                {10,  20,  30,  40,  50}
        };

                for (int i = 0; i < matrix.length; i++) {
                    for (int j= 0; j<matrix[i].length; j++ ) {
                        System.out.println(matrix[i][j]);
                    }
                    System.out.println();
                }
                    for (int i = 0; i < matrix.length; i++) {
                        for (int j = 0; j < matrix[i].length; j++) {
                            System.out.println(matrix[i][j]);
                        }
                        for  (int j = 0; j < matrix[i].length; j++) {
                            System.out.println(matrix[i][j]);
                        }
                    }






    }
}
