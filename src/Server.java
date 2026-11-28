import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {

    public static final int PORT = 1099;
    public static final String TEN_DICH_VU = "gptb2";

    public static void main(String[] args) {
        try {
            try {
                LocateRegistry.createRegistry(PORT);
                System.out.println("[*] Da tao RMI registry noi bo tai port " + PORT);
            } catch (Exception bqua) {
                System.out.println("[*] Su dung rmiregistry dang chay san o port " + PORT);
            }

            PhuongTrinhBac2 dichVu = new PhuongTrinhBac2Impl();

            String url = "rmi://localhost:" + PORT + "/" + TEN_DICH_VU;
            Naming.rebind(url, dichVu);

            System.out.println("==========================================");
            System.out.println("  SERVER GIAI PHUONG TRINH BAC 2 DA CHAY");
            System.out.println("  Ten dich vu : " + TEN_DICH_VU);
            System.out.println("  Dia chi     : " + url);
            System.out.println("==========================================");
            System.out.println("Dang cho Client ket noi... (Ctrl+C de dung)");

        } catch (Exception e) {
            System.out.println("[LOI SERVER] " + e.getMessage());
            e.printStackTrace();
        }
    }
}
