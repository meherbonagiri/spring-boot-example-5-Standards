package com.sts.boot.util;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EmployeeStatusCodes {
    SUCCESSFULLY_CREATED("2001", "successfully to saved employee"),
    SUCCESSFULLY_UPDATED("2002", "Successfully updated employee"),
    SUCCESSFULLY_DELETED("2003", "deleted successfully"),
    EMPLOYEE_NOT_FOUND("5001", "Employee Not found in records"),
    SERVER_ERROR("5002", "Something went wrong at server side. Plz try again later.."),
    FETCH_ERROR("5003", "Failed to fetch the employees information from DB");

    private final String code;
    private final String description;

}
