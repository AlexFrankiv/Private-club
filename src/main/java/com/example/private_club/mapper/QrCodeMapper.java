package com.example.private_club.mapper;

import com.example.private_club.dto.QrCodeDTO;
import com.example.private_club.entities.QRCode;

public class QrCodeMapper {
    public static QrCodeDTO toDto(QRCode qrCode) {
        return new QrCodeDTO(
                qrCode.getId(),
                qrCode.getUser().getId(),
                qrCode.getCreatedAt(),
                qrCode.isUsed(),
                qrCode.getUsedAt()
        );
    }
}
