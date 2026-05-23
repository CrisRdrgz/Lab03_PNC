package com.hyrule.sheikahregisterr.services.impl;

import com.hyrule.sheikahregisterr.dto.request.*;
import com.hyrule.sheikahregisterr.dto.response.*;
import com.hyrule.sheikahregisterr.exceptions.ResourceNotFoundException;
import com.hyrule.sheikahregisterr.mappers.SpecimenMapper;
import com.hyrule.sheikahregisterr.model.Specimen;
import com.hyrule.sheikahregisterr.repository.SpecimenRepository;
import com.hyrule.sheikahregisterr.services.SpecimenService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SpecimenServiceImpl implements SpecimenService {

    private final SpecimenRepository specimenRepository;
    private final SpecimenMapper specimenMapper;

    @Override
    @Transactional
    public SpecimenResponse createSpecimen(CreateSpecimenRequest request) {
        return specimenMapper.toDto(
                specimenRepository.save(specimenMapper.toEntityCreate(request))
        );
    }

    @Override
    public PageableResponse<SpecimenResponse> getAllSpecimens(int page, int size, String sortBy, String sortOrder) {
        Sort sort = sortOrder.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Specimen> specimenPage = specimenRepository.findAll(pageable);

        if (specimenPage.isEmpty())
            throw new ResourceNotFoundException("No specimens are registered in Hyrule");

        Page<SpecimenResponse> dtoPage = specimenMapper.toPageDto(specimenPage);

        return PageableResponse.<SpecimenResponse>builder()
                .content(dtoPage.getContent())
                .currentPage(dtoPage.getNumber())
                .totalPages(dtoPage.getTotalPages())
                .totalElements(dtoPage.getTotalElements())
                .pageSize(dtoPage.getSize())
                .isFirst(dtoPage.isFirst())
                .isLast(dtoPage.isLast())
                .build();
    }

    @Override
    public SpecimenResponse getSpecimenById(UUID id) {
        return specimenMapper.toDto(
                specimenRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Specimen not found in Sheikah Slate records"))
        );
    }

    @Override
    @Transactional
    public SpecimenResponse updateSpecimen(UUID id, com.hyrule.sheikahregisterr.dto.request.UpdateSpecimenRequest request) {
        this.getSpecimenById(id);
        return specimenMapper.toDto(
                specimenRepository.save(specimenMapper.toEntityUpdate(request, id))
        );
    }

    @Override
    @Transactional
    public SpecimenResponse deleteSpecimen(UUID id) {
        SpecimenResponse existing = this.getSpecimenById(id);
        specimenRepository.deleteById(id);
        return existing;
    }
}