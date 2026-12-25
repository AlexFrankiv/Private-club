package com.example.private_club.service;

import com.example.private_club.dto.QrCodeCreateDTO;
import com.example.private_club.dto.QrCodeDTO;
import com.example.private_club.dto.UserDTO;

import java.util.List;
import java.util.UUID;

public interface QrCodeService {
    List<QrCodeDTO> getAllQrCodes();
    QrCodeDTO getQrCode(UUID id);
    QrCodeDTO createQrCode(QrCodeCreateDTO dto);
    void deleteQrCode(UUID id);
    UserDTO enterByQr(UUID qrId);
}
