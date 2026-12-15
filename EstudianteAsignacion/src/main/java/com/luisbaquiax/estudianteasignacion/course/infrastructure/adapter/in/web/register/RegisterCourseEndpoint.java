package com.luisbaquiax.estudianteasignacion.course.infrastructure.adapter.in.web.register;

import com.luisbaquiax.estudianteasignacion.course.application.port.in.register.RegisterCourseCommand;
import com.luisbaquiax.estudianteasignacion.course.application.port.in.register.RegisterCourseUseCase;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.error.ApiError;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class RegisterCourseEndpoint {
    private final RegisterCourseUseCase useCase;

    @Operation(summary = "Registrar curso",
            responses =
                    {
                            @ApiResponse(responseCode = "201", description = "Creado")
                            ,
                            @ApiResponse(
                                    responseCode = "400",
                                    description = "Entrada inválida",
                                    content = @Content(
                                            mediaType = "application/json",
                                            schema = @Schema(implementation = ApiError.class)
                                    )
                            ),
                            @ApiResponse(
                                    responseCode = "409",
                                    description = "Ya existe",
                                    content = @Content(
                                            mediaType = "application/json",
                                            schema = @Schema(implementation = ApiError.class)
                                    )
                            ),
                            @ApiResponse(
                                    responseCode = "500",
                                    description = "Error interno",
                                    content = @Content(
                                            mediaType = "application/json",
                                            schema = @Schema(implementation = ApiError.class)
                                    )
                            )
                    })
    @PostMapping
    public ResponseEntity<RegisterCourseResponse> execute(
            @Valid @RequestBody RegisterCourseRequest request
    ) {
        var result = useCase.execute(new RegisterCourseCommand(
                request.codigo(),
                request.nombre(),
                request.cupo()
        ));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new RegisterCourseResponse(
                        result.id(),
                        result.codigo(),
                        result.nombre(),
                        result.cupo()));
    }
}
