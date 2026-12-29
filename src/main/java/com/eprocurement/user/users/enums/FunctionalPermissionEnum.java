package com.eprocurement.user.users.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public enum FunctionalPermissionEnum {
    // PR Module
    PR_CREATION("PR Creation"),PR_APPROVAL("PR Approval"),PR_AMEND("PR Amend"),
    PR_AMEND_APPROVAL("PR Amend Approval"),PR_BU_VIEW("PR Business Unit View");
    private String label;
}
