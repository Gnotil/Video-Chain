package cn.edu.video.mapper;

import cn.edu.video.pojo.dto.page.ScanPageQuery;
import cn.edu.video.pojo.dto.page.StatPageQuery;
import cn.edu.video.pojo.vo.ScanVO;
import cn.edu.video.pojo.vo.StatVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ScanMapper {

    @Select("<script>" +
            "SELECT *, v.id AS videoId, v.name AS videoName FROM tag_scan s" +
            " LEFT JOIN tag_record tr ON s.record_id = tr.id" +
            " LEFT JOIN tag_pack tp ON tr.pack_id = tp.id" +
            " LEFT JOIN video v ON tp.video_id = v.id" +
            " WHERE v.company_id = #{companyId}" +
            "<if test=\"query.videoId != null and query.videoId != ''\">" +
            " AND v.id = #{query.videoId}" +
            "</if>" +
            "<if test=\"query.code != null and query.code != ''\">" +
            " AND tr.code = #{query.code}" +
            "</if>" +
            "<if test=\"query.keyword != null and query.keyword != ''\">" +
            " AND (s.ip LIKE concat('%', #{query.keyword}, '%')" +
            " OR s.location LIKE concat('%', #{query.keyword}, '%')" +
            " OR s.longitude LIKE concat('%', #{query.keyword}, '%')" +
            " OR s.latitude LIKE concat('%', #{query.keyword}, '%'))" +
            "</if>" +
            "<if test=\"query.start != null\">" +
            " AND s.create_time <![CDATA[ >= ]]> #{query.start,jdbcType=TIMESTAMP}" +
            "</if>" +
            "<if test=\"query.end != null\">" +
            " AND s.create_time <![CDATA[ <= ]]> #{query.end,jdbcType=TIMESTAMP}" +
            "</if>" +
            "<if test=\"query.sort\">" +
            " ORDER BY s.id DESC" +
            "</if>" +
            "</script>")
    Page<ScanVO> pageScan(Page<ScanVO> page,
                          @Param("companyId") Long companyId,
                          @Param("query") ScanPageQuery query);

    @Select("<script>" +
            "SELECT longitude, latitude, count(*) AS count FROM tag_scan s" +
            " LEFT JOIN tag_record tr ON s.record_id = tr.id" +
            " LEFT JOIN tag_pack tp ON tr.pack_id = tp.id" +
            " LEFT JOIN video v ON tp.video_id = v.id" +
            " WHERE v.company_id = #{companyId}" +
            "<if test=\"query.videoId != null and query.videoId != ''\">" +
            " AND v.id = #{query.videoId}" +
            "</if>" +
            "<if test=\"query.start != null\">" +
            " AND s.create_time <![CDATA[ >= ]]> #{query.start,jdbcType=TIMESTAMP}" +
            "</if>" +
            "<if test=\"query.end != null\">" +
            " AND s.create_time <![CDATA[ <= ]]> #{query.end,jdbcType=TIMESTAMP}" +
            "</if>" +
            " GROUP BY longitude, latitude;" +
            "</script>")
    List<StatVO> listStat(@Param("companyId") Long companyId,
                          @Param("query") StatPageQuery query);
}
