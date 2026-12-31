package com.MyProject.bookkaro.common.error;

import java.time.Instant;
import java.util.Map;

public record ApiError(Instant timestamp, int status, String message, Map<String,String> errors
) {

   public static ApiError create(Instant timestamp, int status, String message, Map<String,String> errors) {

       return new ApiError(Instant.now(), status, message, errors);
   }
}
