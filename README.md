# Java RMI – Giải phương trình bậc 2

Client gọi từ xa Server qua Java RMI với tên dịch vụ `gptb2`, gửi 3 hệ số (a; b; c).
Server kiểm tra dữ liệu (NaN, Infinity, a = 0), giải phương trình và trả kết quả về Client.

## Cấu trúc

| File | Vai trò |
|---|---|
| `src/PhuongTrinhBac2.java` | Remote interface |
| `src/PhuongTrinhBac2Impl.java` | Cài đặt dịch vụ, kiểm tra dữ liệu |
| `src/Server.java` | Đăng ký dịch vụ `gptb2` vào RMI registry (cổng 1099) |
| `src/Client.java` | Lookup, nhập a, b, c (tham số hoặc bàn phím, gõ `x` để thoát) |
| `src/run-*.bat` | Chạy nhanh từng bước trên Windows |
| `dung-jdk8.bat` | Chuyển cửa sổ CMD sang JDK 8 (cần cho `rmic`) |
| `HUONG-DAN-CHAY.txt` | Hướng dẫn chạy chi tiết |
| `2351220193-img/` | Ảnh chụp kết quả chạy trên CMD |

## Chạy nhanh (JDK 8)

```bat
javac -d classes src\*.java
cd classes
rmic -vcompat PhuongTrinhBac2Impl
rmiregistry 1099          :: cửa sổ 1
java Server               :: cửa sổ 2
java Client 1 -3 2        :: cửa sổ 3
```

Hoặc chạy `src\run-Server.bat` rồi `src\run-Client.bat`.

> `rmic` (sinh Skeleton) chỉ có trong JDK 8. Chương trình vẫn chạy được trên JDK mới hơn, khi đó stub được tạo tự động.
