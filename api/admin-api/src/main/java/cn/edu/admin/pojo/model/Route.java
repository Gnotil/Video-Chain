package cn.edu.admin.pojo.model;

import lombok.Data;

import java.util.List;

@Data
public class Route {
    private Long id;
    private Long pid;
    private String name;
    private String icon;
    private String path;
    private String component;
    private String redirect;
    private Integer sort;
    private Boolean hidden;
    private List<String> roles;
}
