package com.project6.groundoperation.Controller;

import com.project6.groundoperation.dto.OperationsStatusDto;
import com.project6.groundoperation.Service.OperationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/operations")
@CrossOrigin("*")
public class OperationsController {

    @Autowired
    private OperationsService operationsService;

    @GetMapping("/{flightId}/status")
    public OperationsStatusDto getOperationStatus(@PathVariable Long flightId) {

        return operationsService.getOperationStatus(flightId);

    }

}