package com.project6.groundoperation.Service;

import com.project6.groundoperation.dto.OperationsStatusDto;

public interface OperationsService {

    OperationsStatusDto getOperationStatus(Long flightId);

}