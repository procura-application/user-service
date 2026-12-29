package com.eprocurement.user.users.controller;

import com.eprocurement.user.common.dto.ApiResponse;
import com.eprocurement.user.common.dto.PageRequestDto;
import com.eprocurement.user.common.utils.CommonUtil;
import com.eprocurement.user.users.dto.PermissionsResponseDto;
import com.eprocurement.user.users.dto.UserCreationRequestDto;
import com.eprocurement.user.users.dto.UserCreationResponseDto;
import com.eprocurement.user.users.dto.UserListResponseDto;
import com.eprocurement.user.users.service.UserManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/management/")
@RequiredArgsConstructor
@Slf4j
public class UserManagementController {

    private final UserManagementService userManagementService;


    @PatchMapping("")
    public ResponseEntity<ApiResponse<UserCreationResponseDto>> createOrUpdateBuyer(@Valid @RequestBody UserCreationRequestDto userCreationRequestDto){
        ApiResponse<UserCreationResponseDto> userCreationResponseDto = userManagementService.createOrUpdateBuyer(userCreationRequestDto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(userCreationResponseDto.getData().getUsername())
                .toUri();
        return ResponseEntity.created(location).body(userCreationResponseDto);
    }

    @GetMapping("permissions")
    public ResponseEntity<ApiResponse<List<PermissionsResponseDto>>> getPermissionsList(){
        ApiResponse<List<PermissionsResponseDto>> apiResponse = ApiResponse.<List<PermissionsResponseDto>>builder()
                .status(HttpStatus.OK.value())
                .data(userManagementService.getPermissionsList())
                .errorList(null)
                .message("Permissions Retrieved Successfully")
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("buyers")
    public ResponseEntity<ApiResponse<Page<UserListResponseDto>>> getBuyersList(@RequestParam(required = false) PageRequestDto pageRequestDto){
        ApiResponse<Page<UserListResponseDto>> apiResponse = ApiResponse.<Page<UserListResponseDto>>builder()
                .status(HttpStatus.OK.value())
                .data(userManagementService.getBuyersList(pageRequestDto))
                .errorList(null)
                .message("Users Retrieved Successfully")
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("user")
    public ResponseEntity<ApiResponse<UserCreationResponseDto>> getUserDetails(@RequestParam String userId){
        return CommonUtil.returnOkResponse(userManagementService.getUserData(userId),"User Details Retrieved Successfully");
    }
}
