package kh.edu.istad.stockmanagment.dto;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
