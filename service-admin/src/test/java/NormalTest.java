import cn.edu.admin.service.SysRoleService;
import cn.edu.redis.component.RedisService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class NormalTest extends BaseTest {

    @Autowired
    private SysRoleService roleService;

    @Autowired
    private RedisService redisService;

    @Test
    public void mysql() {
        System.out.println(roleService.list());
    }

    @Test
    public void redis() {
        redisService.set("hello", "world");
        System.out.println(redisService.get("hello"));
    }
}
