package com.eprocurement.user.users.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PermissionsResponseDto {

    private String permissionKey;
    private String permissionLabel;
}
