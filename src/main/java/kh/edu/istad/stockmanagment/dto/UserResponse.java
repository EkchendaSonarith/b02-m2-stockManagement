package kh.edu.istad.stockmanagment.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String isActive
) {
}
