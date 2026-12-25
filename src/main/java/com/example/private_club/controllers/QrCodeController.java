package com.example.private_club.controllers;

import com.example.private_club.dto.QrCodeCreateDTO;
import com.example.private_club.dto.QrCodeDTO;
import com.example.private_club.dto.UserDTO;
import com.example.private_club.service.QrCodeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class QrCodeController {
    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping("/qr-codes")
    public List<QrCodeDTO> getAllQrCodes() {
        return qrCodeService.getAllQrCodes();
    }

    @GetMapping("/qr-codes/{id}")
    @ResponseStatus(HttpStatus.OK)
    public QrCodeDTO getQrCode(@PathVariable UUID id) {
        return qrCodeService.getQrCode(id);
    }

    @PostMapping("/qr-codes")
    @ResponseStatus(HttpStatus.CREATED)
    public QrCodeDTO createQrCode(@Valid @RequestBody QrCodeCreateDTO dto) {
        return qrCodeService.createQrCode(dto);
    }

    @DeleteMapping("/qr-codes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteQrCode(@PathVariable UUID id) {
        qrCodeService.deleteQrCode(id);
    }

    @PostMapping("/qr-codes/{qrId}/enter")
    @ResponseStatus(HttpStatus.OK)
    public UserDTO enterByQr(@PathVariable UUID qrId) {
        return qrCodeService.enterByQr(qrId);
    }
}
