import java.util.Locale;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class PhuongTrinhBac2Impl extends UnicastRemoteObject
        implements PhuongTrinhBac2 {

    private static final long serialVersionUID = 1L;

    public PhuongTrinhBac2Impl() throws RemoteException {
        super();
    }

    @Override
    public String giaiPhuongTrinh(double a, double b, double c)
            throws RemoteException {

        System.out.printf("[SERVER] Nhan yeu cau tu Client: a=%s, b=%s, c=%s%n",
                a, b, c);

        String loi = kiemTraDuLieu(a, b, c);
        if (loi != null) {
            System.out.println("[SERVER] Du lieu khong hop le -> " + loi);
            return "LOI DU LIEU: " + loi;
        }

        String ketQua;
        double delta = b * b - 4 * a * c;

        if (delta < 0) {
            double thuc = -b / (2 * a);
            double ao = Math.abs(Math.sqrt(-delta) / (2 * a));
            ketQua = String.format(Locale.US,
                    "Delta = %.4f < 0 -> Phuong trinh vo nghiem thuc.%n"
                  + "  (Nghiem phuc: x1 = %.4f + %.4fi ; x2 = %.4f - %.4fi)",
                    delta, thuc, ao, thuc, ao);
        } else if (delta == 0) {
            double x = -b / (2 * a);
            ketQua = String.format(Locale.US,
                    "Delta = 0 -> Phuong trinh co nghiem kep: x1 = x2 = %.4f", x);
        } else {
            double canDelta = Math.sqrt(delta);
            double x1 = (-b + canDelta) / (2 * a);
            double x2 = (-b - canDelta) / (2 * a);
            ketQua = String.format(Locale.US,
                    "Delta = %.4f > 0 -> Phuong trinh co 2 nghiem phan biet:%n"
                  + "  x1 = %.4f%n  x2 = %.4f",
                    delta, x1, x2);
        }

        System.out.println("[SERVER] Tra ket qua ve Client.");
        return ketQua;
    }

    private String kiemTraDuLieu(double a, double b, double c) {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isNaN(c)) {
            return "He so a, b, c phai la so thuc hop le (nhan duoc NaN).";
        }

        if (Double.isInfinite(a) || Double.isInfinite(b) || Double.isInfinite(c)) {
            return "He so a, b, c khong duoc la vo cuc (Infinity).";
        }

        if (a == 0) {
            return "He so a phai khac 0, neu a = 0 thi day khong phai "
                 + "phuong trinh bac 2.";
        }

        return null;
    }
}
