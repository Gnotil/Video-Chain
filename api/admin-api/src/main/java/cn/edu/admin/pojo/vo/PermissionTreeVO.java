package cn.edu.admin.pojo.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class PermissionTreeVO extends PermissionVO {
    private List<PermissionTreeVO> children;
}
