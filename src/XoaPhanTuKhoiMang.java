import java.util.Scanner;

public class XoaPhanTuKhoiMang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arr = new int[10];   // Mảng có 10 phần tử mặc định = 0

        // Nhập số lượng phần tử thật sự muốn dùng
        System.out.print("Enter number of elements (<= 10): ");
        int n = scanner.nextInt();

        // Nhập giá trị cho mảng
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // Nhập giá trị cần chèn
        System.out.print("Enter value X: ");
        int x = scanner.nextInt();

        // Nhập vị trí cần chèn
        System.out.print("Enter index to insert X: ");
        int index = scanner.nextInt();

        // Kiểm tra index hợp lệ
        if (index < 0 || index > n || n == arr.length) {
            System.out.println("Cannot insert element!");
        } else {
            // Dịch phần tử sang phải
            for (int i = n; i > index; i--) {
                arr[i] = arr[i - 1];
            }

            // Chèn phần tử
            arr[index] = x;
            n++; // Tăng số lượng phần tử thật sự
        }

        // In kết quả
        System.out.print("Array after insert: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
