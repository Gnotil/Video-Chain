package cn.edu.admin.pojo.model;

import lombok.Data;

import java.util.List;

@Data
public class AuthUser {
    private Long id;
    private Long companyId;
    private String username;
    private String password;
    private Boolean enabled;
    private List<String> roles;
    private String authenticationMethod;
}
