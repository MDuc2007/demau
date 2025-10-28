import org.example.BaiHat;
import org.example.BaiHatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class BaiHatServieTest {
    private BaiHatService baiHatService;
    @BeforeEach
    public void setUp() {
        baiHatService=new BaiHatService();
    }
    @Test
    public void testBaiHatServieHopLe() {
        BaiHat baiHat = new BaiHat("BH1","Hung ngu quyet gay","Duc Buh",120f,"Sex");
        baiHatService.addBaiHat(baiHat);
    }
    @Test
    public void testBaiHatServieThoiLuongBienTren() {
        BaiHat baiHat = new BaiHat("BH1","Hung ngu quyet gay","Duc Buh",360f,"Sex");
        baiHatService.addBaiHat(baiHat);
    }
    @Test
    public void testBaiHatServieThoiLuongBienDuoi() {
        BaiHat baiHat = new BaiHat("BH1","Hung ngu quyet gay","Duc Buh",120f,"Sex");
        baiHatService.addBaiHat(baiHat);
    }
    @Test
    public void testBaiHatServieKhongHopLe() {
        BaiHat baiHat = new BaiHat(null,null,null,0.0f,null);
        assertThrows(IllegalArgumentException.class,()->baiHatService.addBaiHat(baiHat));
    }
    @Test
    public void testBaiHatServieThoiLuongNgoaiPhanVung() {
        BaiHat baiHat = new BaiHat("BH1","Hung ngu quyet gay","Duc Buh",365f,"Sex");
        assertThrows(IllegalArgumentException.class,()->baiHatService.addBaiHat(baiHat));
    }
}
