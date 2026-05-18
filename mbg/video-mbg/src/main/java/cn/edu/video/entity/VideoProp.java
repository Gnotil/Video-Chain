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
public class VideoProp implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 视频属性ID（一个视频一份属性）
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 视频ID
     */
    private Long videoId;

    /**
     * 属性名称
     */
    private String name;

    /**
     * 属性内容（JSON格式）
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
