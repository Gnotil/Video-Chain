package cn.edu.gateway.model;

import lombok.Data;

import java.util.List;

@Data
public class Rule {
    private String name;
    private String url;
    private String method;
    private List<String> roles;
}
