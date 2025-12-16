import java.util.Scanner;

public class PhanTuLonNhatTrongMang2CHieu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập kích thước ma trận
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();

        double[][] matrix = new double[rows][cols];

        // Nhập dữ liệu cho ma trận
        System.out.println("Enter values for the matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("matrix[%d][%d] = ", i, j);
                matrix[i][j] = scanner.nextDouble();
            }
        }

        // Giả sử phần tử đầu tiên là lớn nhất
        double max = matrix[0][0];
        int maxRow = 0;
        int maxCol = 0;

        // Tìm phần tử lớn nhất bằng cách duyệt toàn bộ ma trận
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }

        // In kết quả
        System.out.println("The largest element is: " + max);
        System.out.println("Location: row " + maxRow + ", column " + maxCol);
    }
}
