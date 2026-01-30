package com.way.wayai.ai.chatbot;

import com.way.wayai.global.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "chat_session")
public class ChatSession extends BaseEntity {

    @Column(nullable = false)
    private String status; // ACTIVE, COMPLETED 등

    @Column(nullable = true)
    private String pickupLocation;

    @Column(nullable = true)
    private String pickupDateTime; // 단순 문자열 (나중에 LocalDateTime으로)
    @Column(nullable = true)
    private String returnDateTime;

    @Column(nullable = true)
    private String carType;

    public ChatSession(String status) {
        this.status = status;
    }

    public void applySlots(String pickupLocation, String pickupDateTime, String returnDateTime, String carType) {
        if (pickupLocation != null) this.pickupLocation = pickupLocation;
        if (pickupDateTime != null) this.pickupDateTime = pickupDateTime;
        if (returnDateTime != null) this.returnDateTime = returnDateTime;
        if (carType != null) this.carType = carType;
    }

    public void complete() {
        this.status = "COMPLETED";
    }
}
