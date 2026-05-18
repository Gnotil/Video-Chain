package cn.edu.gateway.mapper;

import cn.edu.gateway.model.Rule;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RuleMapper {

    @Results({
//            @Result(id = true, property = "id", column = "id"),
            @Result(property = "roles", column = "id", many = @Many(select = "getRoleValue"))
    })
    @Select("SELECT * FROM sys_permission ORDER BY sort ASC")
    List<Rule> list();

    @Select("SELECT r.value FROM sys_role r" +
            " LEFT JOIN sys_role_permission rp ON r.id = rp.role_id" +
            " WHERE rp.permission_id = #{permissionId}")
    String getRoleValue(@Param("permissionId") String permissionId);

//    SELECT p.name, p.url, p.method, CONCAT('[', GROUP_CONCAT(r.value), ']') AS roles
//    FROM sys_permission p
//    LEFT JOIN sys_role_permission rp ON p.id = rp.permission_id
//    LEFT JOIN sys_role r ON rp.role_id = r.id
//    GROUP BY p.id;
}
