import java.util.Scanner;

public class TimPhanTuNho {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int size = scanner.nextInt();

        int[] array = new int[size];

        // Nhập giá trị cho mảng
        for (int i = 0; i < size; i++) {
            System.out.print("array[" + i + "] = ");
            array[i] = scanner.nextInt();
        }

        // Giả sử phần tử đầu tiên là nhỏ nhất
        int min = array[0];

        // Tìm phần tử nhỏ nhất
        for (int i = 1; i < size; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }

        System.out.println("The smallest value is: " + min);
    }
}
