package com.hyrule.sheikahregisterr.services;

import com.hyrule.sheikahregisterr.dto.request.*;
import com.hyrule.sheikahregisterr.dto.response.*;
import java.util.UUID;

public interface SpecimenService {
    SpecimenResponse createSpecimen(CreateSpecimenRequest request);
    PageableResponse<SpecimenResponse> getAllSpecimens(int page, int size, String sortBy, String sortOrder);
    SpecimenResponse getSpecimenById(UUID id);
    SpecimenResponse updateSpecimen(UUID id, com.hyrule.sheikahregisterr.dto.request.UpdateSpecimenRequest request);
    SpecimenResponse deleteSpecimen(UUID id);
}