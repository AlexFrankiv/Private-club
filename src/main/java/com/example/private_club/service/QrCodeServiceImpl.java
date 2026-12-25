package com.example.private_club.service;

import com.example.private_club.dto.QrCodeCreateDTO;
import com.example.private_club.dto.QrCodeDTO;
import com.example.private_club.dto.UserDTO;
import com.example.private_club.entities.QRCode;
import com.example.private_club.excepction.ResourceNotFoundException;
import com.example.private_club.mapper.QrCodeMapper;
import com.example.private_club.mapper.UserMapper;
import com.example.private_club.repository.QrCodeRepository;
import com.example.private_club.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class QrCodeServiceImpl implements QrCodeService {

    private final QrCodeRepository qrCodeRepository;
    private final UserRepository userRepository;

    public QrCodeServiceImpl(QrCodeRepository qrCodeRepository,
                             UserRepository userRepository) {
        this.qrCodeRepository = qrCodeRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<QrCodeDTO> getAllQrCodes() {
        return qrCodeRepository.findAllWithUser().stream()
                .map(QrCodeMapper::toDto)
                .toList();
    }

    @Override
    public QrCodeDTO getQrCode(UUID id) {
        var qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("QR-код с id " + id + " не найден"));
        return QrCodeMapper.toDto(qrCode);
    }

    @Override
    public QrCodeDTO createQrCode(QrCodeCreateDTO dto) {
        var user = userRepository.findById(dto.userId())
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь с id " + dto.userId() + " не найден"));

        var qrCode = new QRCode(user);
        qrCodeRepository.save(qrCode);
        return QrCodeMapper.toDto(qrCode);
    }

    @Override
    public void deleteQrCode(UUID id) {
        var qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("QR-код с id " + id + " не найден"));
        qrCodeRepository.delete(qrCode);
    }

    @Override
    @Transactional
    public UserDTO enterByQr(UUID qrId) {
        var qrCode = qrCodeRepository.findByIdAndIsUsedFalse(qrId)
                .orElseThrow(() -> new ResourceNotFoundException("QR-код не найден или уже использован"));

        qrCode.setUsed(true);
        qrCode.setUsedAt(LocalDateTime.now());

        var user = qrCode.getUser();
        var newQrCode = new QRCode(user);
        qrCodeRepository.save(newQrCode);

        return UserMapper.toDto(user);
    }
}
