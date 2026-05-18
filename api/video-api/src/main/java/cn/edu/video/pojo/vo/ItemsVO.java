package cn.edu.video.pojo.vo;

import cn.edu.core.vo.BaseVO;
import com.alibaba.fastjson.JSON;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class ItemsVO extends BaseVO {

    private Long id;
    private String name;
    private String content;

    public List<ItemVO> getContent() {
        return JSON.parseArray(content, ItemVO.class);
    }
}
