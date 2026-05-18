package cn.edu.video.mapper;

import lombok.Data;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;

@Service
public interface TraceMapper {

    @Select("SELECT tr.id AS recordId, v.id AS videoId FROM video v" +
            " LEFT JOIN tag_pack tp ON v.id = tp.video_id" +
            " LEFT JOIN tag_record tr ON tp.id = tr.pack_id" +
            " WHERE tr.code = #{code}")
    RV find(@Param("code") String code);

    @Select("SELECT COUNT(*) FROM video v" +
            " LEFT JOIN tag_pack tp ON v.id = tp.video_id" +
            " LEFT JOIN tag_record tr ON tp.id = tr.pack_id" +
            " WHERE tr.code = #{code}" +
            " AND v.status = true AND tp.status = true AND tr.status = true")
    Boolean isEnabled(@Param("code") String code);

    @Select("SELECT COUNT(*) FROM video v" +
            " LEFT JOIN tag_pack tp ON v.id = tp.video_id" +
            " LEFT JOIN tag_record tr ON tp.id = tr.pack_id" +
            " WHERE tr.code = #{code}" +
            " AND (v.only_first = true OR tp.only_first = true OR tr.only_first = true)")
    Boolean isOnlyFirst(@Param("code") String code);

    @Data
    public static class RV {
        Long recordId;
        Long videoId;
    }
}
