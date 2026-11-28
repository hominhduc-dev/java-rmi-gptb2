import java.rmi.Remote;
import java.rmi.RemoteException;

public interface PhuongTrinhBac2 extends Remote {

    String giaiPhuongTrinh(double a, double b, double c) throws RemoteException;
}
