import java.util.Scanner;

public class NamaBarang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("barang 1");
        String barang1 = input.nextLine();
        System.out.println("Harga 1");
        int harga1 = input.nextInt();
        input.nextLine(); // consume the leftover newline
        System.out.println("barang 2");
        String barang2 = input.nextLine();
        System.out.println("harga 2");
        int harga2 = input.nextInt();
        input.nextLine(); // consume the leftover newline

        System.out.println("=====================");
        System.out.println("nama barang 1 " +barang1);
        System.out.println("harga barang 1 " +harga1);
        System.out.println("nama barang 2 " +barang2);
        System.out.println("harga barang 2 " +harga2);
    }
}