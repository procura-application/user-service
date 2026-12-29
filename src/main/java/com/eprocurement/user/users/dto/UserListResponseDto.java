package com.eprocurement.user.users.dto;

import com.eprocurement.user.common.enums.CommonStatusEnum;
import lombok.Data;

@Data
public class UserListResponseDto {

    private String userId;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private CommonStatusEnum status;
}
