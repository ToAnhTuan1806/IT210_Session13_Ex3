Phần 1: Phân tích

1. Vì sao thiếu CascadeType.ALL gây lỗi?
Lỗi: TransientObjectException: object references an unsaved transient instance

Nguyên nhân:
    Bạn đang save(prescription)
    Nhưng bên trong có danh sách PrescriptionDetail
    Các PrescriptionDetail này chưa được lưu (transient)

Hibernate không tự save các object con nếu không có cascade

Kết quả:
    Hibernate thấy object cha tham chiếu tới object con chưa tồn tại DB
    → throw exception


2. Vì sao nên dùng FetchType.LAZY?
 fetch = FetchType.LAZY
- Nếu dùng EAGER:
    Mỗi lần load Prescription
    Hibernate load luôn toàn bộ PrescriptionDetail
    Nếu nhiều dữ liệu → rất nặng

- LAZY sẽ:
    Chỉ load Prescription trước
    Khi nào gọi getDetails() → mới load chi tiết
=> Tối ưu performance


3. Luồng xử lý:
   Prescription (cha)
   |
   |-- contains --> List<PrescriptionDetail>
   |
   |-- mỗi detail tham chiếu lại Prescription (quan hệ 2 chiều)