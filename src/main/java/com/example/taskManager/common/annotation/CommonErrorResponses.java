package com.example.taskManager.common.annotation;


import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.*;

@Target({
        ElementType.TYPE,
        ElementType.METHOD
})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@ApiResponses({
        @ApiResponse(
                responseCode = "400",
                description = "Validation error",
                content = @Content
        ),
        @ApiResponse(
                responseCode = "403",
                description = "Access denied",
                content = @Content
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Resource not found",
                content = @Content
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = @Content
        )
})
public @interface CommonErrorResponses {
}
