import java.util.Scanner;

public class GopMang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập kích thước mảng 1
        System.out.print("Enter size of array1: ");
        int size1 = scanner.nextInt();
        int[] array1 = new int[size1];

        // Nhập giá trị mảng 1
        System.out.println("Enter elements of array1:");
        for (int i = 0; i < size1; i++) {
            array1[i] = scanner.nextInt();
        }

        // Nhập kích thước mảng 2
        System.out.print("Enter size of array2: ");
        int size2 = scanner.nextInt();
        int[] array2 = new int[size2];

        // Nhập giá trị mảng 2
        System.out.println("Enter elements of array2:");
        for (int i = 0; i < size2; i++) {
            array2[i] = scanner.nextInt();
        }

        // Tạo mảng thứ 3 có kích thước = tổng 2 mảng
        int[] array3 = new int[size1 + size2];

        // Gộp mảng 1 vào mảng 3
        for (int i = 0; i < size1; i++) {
            array3[i] = array1[i];
        }

        // Gộp mảng 2 vào mảng 3, bắt đầu từ vị trí size1
        for (int i = 0; i < size2; i++) {
            array3[size1 + i] = array2[i];
        }

        // In kết quả
        System.out.print("Merged array (array3): ");
        for (int value : array3) {
            System.out.print(value + " ");
        }
    }
}
