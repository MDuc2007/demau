import org.example.XepLoai;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class XepLoaiTest {
    private XepLoai xepLoai;
    @BeforeEach
    public void setUp(){
        xepLoai = new XepLoai();
    }
    @Test
    public void XepLoaiXuatXac(){
        assertThrows(IllegalArgumentException.class, () -> xepLoai.xepLoai(9));
    }
    @Test
    public void XepLoaiGioi(){
        assertThrows(IllegalArgumentException.class, () -> xepLoai.xepLoai(8.5));
    }
    @Test
    public void XepLoaiTrungBinh(){
        assertThrows(IllegalArgumentException.class, () -> xepLoai.xepLoai(6));
    }
    @Test
    public void XepLoaiYeu(){
        assertThrows(IllegalArgumentException.class, () -> xepLoai.xepLoai(2));
    }
    @Test
    public void XepLoaiNgoaiPhanVung(){
        assertThrows(IllegalArgumentException.class, () -> xepLoai.xepLoai(-1));
    }
}
