import java.util.Scanner;
import java.util.regex.Pattern;

public class QuanLySinhVien {
    private static final String REGEX_MSSV = "^B\\d{7}$"; // B và 7 chữ số

    public static void main(String[] args) {
        String[] danhSachMSSV = new String[100];
        int soLuong = 0;
        Scanner sc = new Scanner(System.in);
        int luaChon;

        do {
            System.out.println("\n========= MENU QUAN LY =========");
            System.out.println("1. Them moi MSSV (Co Regex)");
            System.out.println("2. Cap nhat MSSV (Theo Index)");
            System.out.println("3. Xoa MSSV (Theo Ma)");
            System.out.println("4. Hien thi danh sach");
            System.out.println("0. Thoat");
            System.out.print("Lua chon: ");
            luaChon = sc.nextInt();
            sc.nextLine();

            switch (luaChon) {
                case 1:
                    if (soLuong >= 100) {
                        System.out.println("(!) Danh sach da day.");
                    } else {
                        String mssvMoi = nhapVaKiemTraRegex(sc);
                        danhSachMSSV[soLuong++] = mssvMoi;
                        System.out.println("=> Them thanh cong!");
                    }
                    break;

                case 2:
                    System.out.print("Nhap vi tri can sua (0 den " + (soLuong - 1) + "): ");
                    int indexSua = sc.nextInt();
                    sc.nextLine();
                    if (indexSua >= 0 && indexSua < soLuong) {
                        System.out.print("Nhap MSSV moi ");
                        danhSachMSSV[indexSua] = nhapVaKiemTraRegex(sc);
                        System.out.println("=> Cap nhat thanh cong!");
                    } else {
                        System.out.println("(!) Vi tri khong hop le.");
                    }
                    break;

                case 3:
                    System.out.print("Nhap MSSV can xoa: ");
                    String mssvXoa = sc.nextLine();
                    int viTriXoa = -1;
                    for (int i = 0; i < soLuong; i++) {
                        if (danhSachMSSV[i].equals(mssvXoa)) {
                            viTriXoa = i;
                            break;
                        }
                    }
                    if (viTriXoa != -1) {
                        for (int i = viTriXoa; i < soLuong - 1; i++) {
                            danhSachMSSV[i] = danhSachMSSV[i + 1];
                        }
                        danhSachMSSV[soLuong - 1] = null;
                        soLuong--;
                        System.out.println("=> Da xoa thanh cong.");
                    } else {
                        System.out.println("(!) Khong tim thay MSSV nay.");
                    }
                    break;

                case 4:
                    hienThi(danhSachMSSV, soLuong);
                    break;
            }
        } while (luaChon != 0);
    }
    public static String nhapVaKiemTraRegex(Scanner sc) {
        String mssv;
        while (true) {
            System.out.print("Nhap MSSV (Dinh dang Bxxxxxxx): ");
            mssv = sc.nextLine();
            if (Pattern.matches(REGEX_MSSV, mssv)) {
                return mssv;
            }
            System.err.println("(!) Sai dinh dang! MSSV phai bat dau bang 'B' va co 7 chu so phia sau.");
        }
    }

    public static void hienThi(String[] ds, int n) {
        if (n == 0) {
            System.out.println("Danh sach trong.");
            return;
        }
        System.out.println("\n--- DANH SACH MSSV ---");
        for (int i = 0; i < n; i++) {
            System.out.printf("[%d] %s%n", i, ds[i]);
        }
    }
}