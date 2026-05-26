# Phần 1 - Phân tích logic

**1. Lỗi tính sai cân nặng lẻ (Làm tròn sai):**
* **Nguyên nhân:** Mã nguồn dùng hàm `Math.floor(weightKg - 1)` (làm tròn xuống).
* **Hậu quả:** Đơn hàng 1.5kg sẽ bị tính là 1.5 - 1 = 0.5, làm tròn xuống thành 0. Khách hàng không bị tính tiền cho 0.5kg vượt mức. Cần phải thay bằng hàm `Math.ceil()` (làm tròn lên).

**2. Lỗi giá cước tại ngưỡng biên (Hiệu ứng vách đá):**
* **Nguyên nhân:** Mã nguồn đang nhân toàn bộ khoảng cách với một mức giá cố định (`distanceKm * 5000` hoặc `* 4000`).
* **Hậu quả:** Giao hàng 49km mất 245.000đ (49 * 5000), nhưng giao 50km lại chỉ mất 200.000đ (50 * 4000). Cần phải sửa thành cách tính cước lũy tiến bậc thang (giống tính tiền điện).