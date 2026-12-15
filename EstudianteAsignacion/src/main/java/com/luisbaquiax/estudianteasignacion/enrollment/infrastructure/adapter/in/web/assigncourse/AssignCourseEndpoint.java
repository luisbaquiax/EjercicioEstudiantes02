package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.in.web.assigncourse;

import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse.AssignCourseCommand;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse.AssignCourseUseCase;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.error.ApiError;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/api/students/{id}/courses")
@RequiredArgsConstructor
public class AssignCourseEndpoint {
    private final AssignCourseUseCase useCase;

    @Operation(summary = "Asignar curso",
            responses =
                    {
                            @ApiResponse(responseCode = "201", description = "Asignado")
                            ,
                            @ApiResponse(responseCode = "400", description = "Entrada inválida",
                                    content = @io.swagger.v3.oas.annotations.media.Content(
                                            mediaType = "application/json",
                                            schema = @io.swagger.v3.oas.annotations.media.Schema(
                                                    implementation = ApiError.class))),
                            @ApiResponse(responseCode = "404", description = "Recurso inexistente",
                                    content = @io.swagger.v3.oas.annotations.media.Content(
                                            mediaType = "application/json",
                                            schema = @io.swagger.v3.oas.annotations.media.Schema(
                                                    implementation = ApiError.class))),
                            @ApiResponse(responseCode = "409", description = "Regla de negocio",
                                    content = @io.swagger.v3.oas.annotations.media.Content(
                                            mediaType = "application/json",
                                            schema = @io.swagger.v3.oas.annotations.media.Schema(
                                                    implementation = ApiError.class))),
                            @ApiResponse(responseCode = "500", description = "Error interno",
                                    content = @io.swagger.v3.oas.annotations.media.Content(
                                            mediaType = "application/json",
                                            schema = @io.swagger.v3.oas.annotations.media.Schema(
                                                    implementation = ApiError.class)))
                    })
    @PostMapping
    public ResponseEntity<AssignCourseResponse> execute(
            @PathVariable Long id,
            @Valid @RequestBody AssignCourseRequest request
    ) {
        var result = useCase.execute(new AssignCourseCommand(id, request.courseId()));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AssignCourseResponse(
                        result.id(),
                        result.studentId(),
                        result.courseId(),
                        result.fechaAsignacion()
                ));
    }
}
