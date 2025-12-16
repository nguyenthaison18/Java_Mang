import java.util.Scanner;

public class TImGiaTriLonNhatTrongMang {
    public static void main(String[] args) {

        int size;
        int[] array;
        Scanner scanner = new Scanner(System.in);

        // Nhập kích thước mảng
        do {
            System.out.print("Enter a size: ");
            size = scanner.nextInt();
            if (size > 20)
                System.out.println("Size should not exceed 20");
        } while (size > 20);

        // Khởi tạo mảng
        array = new int[size];

        // Nhập phần tử
        for (int i = 0; i < array.length; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        // In danh sách
        System.out.println("Property list:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + "\t");
        }

        // Tìm giá trị lớn nhất
        int max = array[0];
        int index = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
                index = i;
            }
        }

        System.out.println(
                "\nThe largest property value in the list is " + max +
                        ", at index " + index
        );
    }
}
