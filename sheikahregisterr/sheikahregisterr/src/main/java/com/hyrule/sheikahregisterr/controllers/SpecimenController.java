package com.hyrule.sheikahregisterr.controllers;

import com.hyrule.sheikahregisterr.dto.request.*;
import com.hyrule.sheikahregisterr.dto.response.*;
import com.hyrule.sheikahregisterr.services.SpecimenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/specimens")
@RequiredArgsConstructor
public class SpecimenController {

    private final SpecimenService specimenService;

    private <T> ResponseEntity<GeneralResponse<T>> buildResponse(
            T data, String message, HttpStatus status, HttpServletRequest request) {

        GeneralResponse<T> response = GeneralResponse.<T>builder()
                .message(message)
                .status(status.value())
                .timestamp(LocalDateTime.now())
                .uri(request.getRequestURI())
                .data(data)
                .build();
        return ResponseEntity.status(status).body(response);
    }

    @PostMapping
    public ResponseEntity<GeneralResponse<SpecimenResponse>> create(
            @Valid @RequestBody CreateSpecimenRequest request,
            HttpServletRequest httpRequest) {
        return buildResponse(specimenService.createSpecimen(request),
                "Specimen registered successfully", HttpStatus.CREATED, httpRequest);
    }

    @GetMapping
    public ResponseEntity<GeneralResponse<PageableResponse<SpecimenResponse>>> getAll(
            @RequestParam(defaultValue = "0")    int page,
            @RequestParam(defaultValue = "10")   int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc")  String sortOrder,
            HttpServletRequest httpRequest) {
        return buildResponse(specimenService.getAllSpecimens(page, size, sortBy, sortOrder),
                "Specimens retrieved successfully", HttpStatus.OK, httpRequest);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> getById(
            @PathVariable UUID id, HttpServletRequest httpRequest) {
        return buildResponse(specimenService.getSpecimenById(id),
                "Specimen found", HttpStatus.OK, httpRequest);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> update(
            @PathVariable UUID id,
            @RequestBody com.hyrule.sheikahregisterr.dto.request.UpdateSpecimenRequest request,
            HttpServletRequest httpRequest) {
        return buildResponse(specimenService.updateSpecimen(id, request),
                "Specimen updated successfully", HttpStatus.OK, httpRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> delete(
            @PathVariable UUID id, HttpServletRequest httpRequest) {
        return buildResponse(specimenService.deleteSpecimen(id),
                "Specimen deleted successfully", HttpStatus.OK, httpRequest);
    }
}