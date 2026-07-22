package com.project6.gate.dto;

import jakarta.validation.constraints.NotBlank;

public class GateDto {

    private Long id;

    @NotBlank(message = "Gate Number is required")
    private String gateNumber;

    @NotBlank(message = "Terminal is required")
    private String terminal;

    @NotBlank(message = "Status is required")
    private String status;

    public GateDto() {
    }

    public GateDto(Long id, String gateNumber, String terminal, String status) {
        this.id = id;
        this.gateNumber = gateNumber;
        this.terminal = terminal;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGateNumber() {
        return gateNumber;
    }

    public void setGateNumber(String gateNumber) {
        this.gateNumber = gateNumber;
    }

    public String getTerminal() {
        return terminal;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}