package com.example.demo.dto;

public class UpdateUserRequest {
    private Long roleId;
    private String branchLocation;

    public Long getRoleId() { return roleId; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }
    public String getBranchLocation() { return branchLocation; }
    public void setBranchLocation(String branchLocation) { this.branchLocation = branchLocation; }
}
