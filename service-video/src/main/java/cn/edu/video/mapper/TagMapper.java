package cn.edu.video.mapper;

import cn.edu.video.pojo.dto.page.TagPackPageQuery;
import cn.edu.video.pojo.dto.page.TagRecordPageQuery;
import cn.edu.video.pojo.vo.TagPackVO;
import cn.edu.video.pojo.vo.TagRecordVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;

@Service
public interface TagMapper {

    @Select("<script>" +
            "SELECT *, v.id AS videoId, v.name AS videoName FROM tag_pack tp" +
            " LEFT JOIN video v ON tp.video_id = v.id" +
            " WHERE v.company_id = #{companyId}" +
            "<if test=\"query.status != null\">" +
            " AND tp.status = #{query.status}" +
            "</if>" +
            "<if test=\"query.videoId != null and query.videoId != ''\">" +
            " AND v.id = #{query.videoId}" +
            "</if>" +
            "<if test=\"query.sort\">" +
            " ORDER BY tp.id DESC" +
            "</if>" +
            "<if test=\"!query.sort\">" +
            " ORDER BY tp.id ASC" +
            "</if>" +
            "</script>")
    Page<TagPackVO> pagePack(Page<TagPackVO> page,
                             @Param("companyId") Long companyId,
                             @Param("query") TagPackPageQuery query);

    @Select("<script>" +
            "SELECT *, v.id AS videoId, v.name AS videoName FROM tag_record tr" +
            " LEFT JOIN tag_pack tp ON tr.pack_id = tp.id" +
            " LEFT JOIN video v ON tp.video_id = v.id" +
            " WHERE v.company_id = #{companyId}" +
            "<if test=\"query.status != null\">" +
            " AND tr.status = #{query.status}" +
            "</if>" +
            "<if test=\"query.code != null and query.code != ''\">" +
            " AND tr.code = #{query.code}" +
            "</if>" +
            "<if test=\"query.videoId != null and query.videoId != ''\">" +
            " AND v.id = #{query.videoId}" +
            "</if>" +
            "<if test=\"query.sort\">" +
            " ORDER BY tr.id DESC" +
            "</if>" +
            "<if test=\"!query.sort\">" +
            " ORDER BY tr.id ASC" +
            "</if>" +
            "</script>")
    Page<TagRecordVO> pageRecord(Page<TagRecordVO> page,
                                 @Param("companyId") Long companyId,
                                 @Param("query") TagRecordPageQuery query);
}
