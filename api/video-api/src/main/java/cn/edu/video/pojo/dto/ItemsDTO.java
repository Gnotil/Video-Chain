package cn.edu.video.pojo.dto;

import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class ItemsDTO {

    @ApiModelProperty(value = "模板名称")
    @NotEmpty(message = "模板名称不能为空")
    private String name;

    @ApiModelProperty(value = "模板内容（JSON格式）")
    private List<ItemDTO> content;

    public String getContent() {
        if (content == null) return null;
        return JSON.toJSONString(content);
    }
}
