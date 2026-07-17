    // 03.	Develop a program to perform matrix addition and subtraction
    import java.util.Scanner;
    class Matrix{
        private int[][] data;
        private int rows, cols;

        public Matrix(int rows, int cols) {
            this.rows = rows;
            this.cols = cols;
            this.data = new int[rows][cols];
        }

        public void setMatrixData(Scanner scanner) {
            System.out.println("Enter matrix elements for a " + rows + "x" + cols + " matrix:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    data[i][j] = scanner.nextInt();
                }
            }
        }

        public void addition(Matrix other) {
            if (this.rows != other.rows || this.cols != other.cols) {
                System.out.println("Matrices must have the same dimensions for addition.");
                return;
            }

            Matrix result = new Matrix(rows, cols);
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    result.data[i][j] = this.data[i][j] + other.data[i][j];
                }
            }

            System.out.println("Result of Matrix Addition:");
            result.display();
        }

        public void subtraction(Matrix other) {
            if (this.rows != other.rows || this.cols != other.cols) {
                System.out.println("Matrices must have the same dimensions for subtraction.");
                return;
            }

            Matrix result = new Matrix(rows, cols);
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    result.data[i][j] = this.data[i][j] - other.data[i][j];
                }
            }

            System.out.println("Result of Matrix Subtraction:");
            result.display();
        }

        public void display() {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(data[i][j] + " ");
                }
                System.out.println();
            }
        }
    }

    class AssignmentQ3 {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            Matrix matrix1 = new Matrix(2, 3);
            Matrix matrix2 = new Matrix(2, 3);
            
            matrix1.setMatrixData(sc);
            matrix2.setMatrixData(sc);
            matrix1.addition(matrix2);
            matrix1.subtraction(matrix2);
        }
    }