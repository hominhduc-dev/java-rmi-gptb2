import java.rmi.Naming;
import java.util.Scanner;

public class Client {

    public static final String THOAT = "x";

    public static void main(String[] args) {
        try {
            String url = "rmi://localhost:" + Server.PORT + "/" + Server.TEN_DICH_VU;

            PhuongTrinhBac2 dichVu = (PhuongTrinhBac2) Naming.lookup(url);
            System.out.println("[*] Da ket noi den dich vu: " + url);

            if (args.length == 3) {
                double a = Double.parseDouble(args[0]);
                double b = Double.parseDouble(args[1]);
                double c = Double.parseDouble(args[2]);
                goiVaInKetQua(dichVu, a, b, c);
                return;
            }

            Scanner sc = new Scanner(System.in);
            System.out.println();
            System.out.println("--- Giai phuong trinh: a*x^2 + b*x + c = 0 ---");
            System.out.println("    Go \"" + THOAT + "\" o bat ky o nhap nao de thoat.");

            int lan = 0;
            while (true) {
                lan++;
                System.out.println();
                System.out.println("===== Phuong trinh thu " + lan + " =====");

                Double a = docSo(sc, "Nhap a = ");
                if (a == null) { break; }
                Double b = docSo(sc, "Nhap b = ");
                if (b == null) { break; }
                Double c = docSo(sc, "Nhap c = ");
                if (c == null) { break; }

                goiVaInKetQua(dichVu, a, b, c);
            }

            System.out.println();
            System.out.println("Da thoat chuong trinh Client. Tam biet!");

        } catch (NumberFormatException e) {
            System.out.println("[LOI CLIENT] Tham so phai la so. Vi du: java Client 1 -3 2");
        } catch (Exception e) {
            System.out.println("[LOI CLIENT] " + e.getMessage());
            System.out.println("Kiem tra lai: rmiregistry va Server da chay chua?");
        }
    }

    private static void goiVaInKetQua(PhuongTrinhBac2 dichVu,
                                      double a, double b, double c)
            throws java.rmi.RemoteException {

        System.out.printf("%n[*] Trieu goi tu xa giaiPhuongTrinh(%s, %s, %s)...%n",
                a, b, c);

        String ketQua = dichVu.giaiPhuongTrinh(a, b, c);

        System.out.println("==========================================");
        System.out.println("  KET QUA TU SERVER");
        System.out.println("==========================================");
        System.out.println(ketQua);
        System.out.println("==========================================");
    }

    private static Double docSo(Scanner sc, String loiNhac) {
        while (true) {
            System.out.print(loiNhac);

            if (!sc.hasNext()) {
                return null;
            }
            String s = sc.next().trim();

            if (s.equalsIgnoreCase(THOAT)) {
                return null;
            }
            try {
                return Double.valueOf(s);
            } catch (NumberFormatException e) {
                System.out.println("  -> \"" + s + "\" khong phai so. "
                        + "Nhap lai, hoac go \"" + THOAT + "\" de thoat.");
            }
        }
    }
}
