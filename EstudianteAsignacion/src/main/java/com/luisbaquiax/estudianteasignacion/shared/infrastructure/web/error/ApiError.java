package com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.error;

import java.time.Instant;
import java.util.List;

public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String code,
        String message,
        String path,
        List<Detail> details) {
    public record Detail(String field, String message) {
    }
}
