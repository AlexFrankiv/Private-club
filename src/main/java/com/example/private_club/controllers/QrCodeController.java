package com.example.private_club.controllers;

import com.example.private_club.dto.QrCodeCreateDTO;
import com.example.private_club.dto.QrCodeDTO;
import com.example.private_club.dto.UserDTO;
import com.example.private_club.service.QrCodeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/qr-codes")
public class QrCodeController {
    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping
    public List<QrCodeDTO> getAllQrCodes() {
        return qrCodeService.getAllQrCodes();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public QrCodeDTO getQrCode(@PathVariable UUID id) {
        return qrCodeService.getQrCode(id);
    }

    @PostMapping
    public ResponseEntity<QrCodeDTO> createQrCode(
            @Valid @RequestBody QrCodeCreateDTO dto,
            UriComponentsBuilder builder) {

        QrCodeDTO created = qrCodeService.createQrCode(dto);

        URI location = builder
                .path("/api/v1/qr-codes/{id}")
                .build(created.id());

        return ResponseEntity.created(location).body(created);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteQrCode(@PathVariable UUID id) {
        qrCodeService.deleteQrCode(id);
    }

    @PostMapping("/{qrId}/enter")
    @ResponseStatus(HttpStatus.OK)
    public UserDTO enterByQr(@PathVariable UUID qrId) {
        return qrCodeService.enterByQr(qrId);
    }
}
