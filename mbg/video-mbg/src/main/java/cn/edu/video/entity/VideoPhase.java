package cn.edu.video.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class VideoPhase implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 视频环节ID（一个视频多份环节）
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 视频ID
     */
    private Long videoId;

    /**
     * 环节名称
     */
    private String name;

    /**
     * 环节内容（JSON格式）
     */
    private String content;

    /**
     * 存证ID
     */
    private String txId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 逻辑删除：0未删除、1已删除
     */
    private Integer deleted;


}
