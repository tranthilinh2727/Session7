//3
package ra.session7.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity //Đánh dấu là entity để ánh xạ
@AllArgsConstructor //là ano của lombok-tự động tạo contructor với đầy đủ tham số
@NoArgsConstructor //tự động tạo contructor đầy đủ tham số
@Data //tự động sinh getter setter
@Builder //cho phép sử dụng builder parter để khởi tạo đối tượng một cach linh hoạt
@Table(name ="categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cateId;
    private String cateName;
    private String description;
    private Boolean status;
}
