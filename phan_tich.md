# Phân tích: Vì sao không dùng System.out.println() trên Production

- Không lưu trữ log lâu dài:
    - System.out.println() chỉ in ra console, khi server restart hoặc log bị mất thì không thể truy vết lỗi cũ.

- Khó phân loại và tìm kiếm:
    - Không có level log như INFO, WARN, ERROR nên khó filter log khi hệ thống lớn.

- Không hỗ trợ stacktrace và monitoring chuyên nghiệp:
    - printStackTrace() in lỗi thủ công, khó tích hợp với ELK, Grafana, Splunk hoặc các hệ thống giám sát log Production.