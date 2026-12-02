package com.youngkim.portfolio.admin.exception

import org.springframework.http.HttpStatus

class AdminException(
    httpStatus: HttpStatus,
    message:String
): RuntimeException(message) {
    val httpStatus: HttpStatus = httpStatus
}