package com.example.demo.dto;

public class UserDto {
    private Long id;
    private String username;
    private Long roleId;
    private String roleName;
    private String branchLocation;

    public UserDto() {}

    public UserDto(Long id, String username, Long roleId, String roleName, String branchLocation) {
        this.id = id;
        this.username = username;
        this.roleId = roleId;
        this.roleName = roleName;
        this.branchLocation = branchLocation;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Long getRoleId() { return roleId; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
    public String getBranchLocation() { return branchLocation; }
    public void setBranchLocation(String branchLocation) { this.branchLocation = branchLocation; }
}
