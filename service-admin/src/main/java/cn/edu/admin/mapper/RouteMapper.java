package cn.edu.admin.mapper;

import cn.edu.admin.pojo.model.Route;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RouteMapper {

    @Results({
            @Result(id = true, property = "id", column = "id"),
            @Result(property = "roles", column = "id", many = @Many(select = "getRoleValue"))
    })
    @Select("SELECT * FROM sys_menu ORDER BY sort ASC")
    List<Route> list();

    @Select("SELECT r.value FROM sys_role r" +
            " LEFT JOIN sys_role_menu rm ON r.id = rm.role_id" +
            " WHERE rm.menu_id = #{menuId}")
    String getRoleValue(@Param("menuId") String menuId);
}
