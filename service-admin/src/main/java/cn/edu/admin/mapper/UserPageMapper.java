package cn.edu.admin.mapper;

import cn.edu.admin.pojo.dto.page.UserPageQuery;
import cn.edu.admin.pojo.vo.RoleVO;
import cn.edu.admin.pojo.vo.UserRecordVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Service;

@Service
public interface UserPageMapper {

    @Results({
            @Result(id = true, property = "id", column = "id"),
            @Result(property = "roles", column = "id", many = @Many(select = "getRole"))
    })
    @Select("<script>" +
            "SELECT c.name AS companyName, u.* FROM sys_user AS u" +
            " LEFT JOIN sys_company AS c ON u.company_id = c.id" +
            "<if test=\"query.roleId != null\">" +
            " LEFT JOIN sys_user_role AS ur ON u.id = ur.user_id" +
            "</if>" +
            " WHERE u.deleted = 0" +
            "<if test=\"query.companyId != null\">" +
            " AND u.company_id = #{query.companyId}" +
            "</if>" +
            "<if test=\"query.roleId != null\">" +
            " AND ur.role_id = #{query.roleId}" +
            "</if>" +
            "<if test=\"query.keyword != null and query.keyword != ''\">" +
            " AND (u.name LIKE concat('%', #{query.keyword}, '%')" +
            " OR u.phone LIKE concat('%', #{query.keyword}, '%')" +
            " OR u.email LIKE concat('%', #{query.keyword}, '%'))" +
            "</if>" +
            "<if test=\"query.roleId != null and query.roleId != ''\">" +
            " GROUP BY u.id" +
            "</if>" +
            "<if test=\"query.sort\">" +
            " ORDER BY u.create_time DESC" +
            "</if>" +
            "</script>")
    Page<UserRecordVO> allPage(Page<UserRecordVO> page,
                            @Param("query") UserPageQuery query);

    @Results({
            @Result(id = true, property = "id", column = "id"),
            @Result(property = "roles", column = "id", many = @Many(select = "getRole"))
    })
    @Select("<script>" +
            "SELECT u.* FROM sys_user AS u" +
            "<if test=\"query.roleId != null\">" +
            " LEFT JOIN sys_user_role AS ur ON u.id = ur.user_id" +
            "</if>" +
            " WHERE u.deleted = 0 AND u.company_id = #{companyId}" +
            "<if test=\"query.roleId != null\">" +
            " AND ur.role_id = #{query.roleId}" +
            "</if>" +
            "<if test=\"query.keyword != null and query.keyword != ''\">" +
            " AND (u.name LIKE concat('%', #{query.keyword}, '%')" +
            " OR u.phone LIKE concat('%', #{query.keyword}, '%')" +
            " OR u.email LIKE concat('%', #{query.keyword}, '%'))" +
            "</if>" +
            "<if test=\"query.roleId != null and query.roleId != ''\">" +
            " GROUP BY u.id" +
            "</if>" +
            "<if test=\"query.sort\">" +
            " ORDER BY u.create_time DESC" +
            "</if>" +
            "</script>")
    Page<UserRecordVO> page(Page<UserRecordVO> page,
                            @Param("companyId") Long companyId,
                            @Param("query") UserPageQuery query);

    @Select("SELECT r.* FROM sys_role r" +
            " LEFT JOIN sys_user_role ur ON r.id = ur.role_id" +
            " WHERE ur.user_id = #{userId}")
    RoleVO getRole(@Param("userId") String userId);
}
