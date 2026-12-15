package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.in.web.liststudentcourses;

import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.liststudentcourses.ListStudentCoursesQuery;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.liststudentcourses.ListStudentCoursesUseCase;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.error.ApiError;

import lombok.RequiredArgsConstructor;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
@RestController
@RequestMapping("/api/students/{id}/courses")
@RequiredArgsConstructor
public class ListStudentCoursesEndpoint {
    private final ListStudentCoursesUseCase useCase;
    @Operation(summary = "Listar cursos del estudiante",
        responses =
        {
            @ApiResponse(responseCode = "200", description = "Cursos")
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
                        responseCode = "404",
                        description = "Estudiante inexistente",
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
    @GetMapping
    public List<ListStudentCoursesResponse> execute(@PathVariable Long id) {
        return useCase.execute(new ListStudentCoursesQuery(id))
                .stream()
                .map(result -> new ListStudentCoursesResponse(
                        result.id(),
                        result.codigo(),
                        result.nombre(),
                        result.cupo()
                ))
                .toList();
    }
}
