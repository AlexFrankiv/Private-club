package com.example.private_club.repository;

import com.example.private_club.entities.QRCode;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QRCode, UUID> {

    Optional<QRCode> findByIdAndIsUsedFalse(UUID id);

    @Override
    @EntityGraph(attributePaths = "user")
    List<QRCode> findAll();
}
