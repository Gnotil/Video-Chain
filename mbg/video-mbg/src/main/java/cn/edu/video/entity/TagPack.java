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
public class TagPack implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 标签码包ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 企业ID
     */
    private Long companyId;

    /**
     * 视频ID
     */
    private Long videoId;

    /**
     * 申请数量
     */
    private Integer count;

    /**
     * 仅首次扫码可见
     */
    private Boolean onlyFirst;

    /**
     * 标签状态：false禁用、true启用
     */
    private Boolean status;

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
