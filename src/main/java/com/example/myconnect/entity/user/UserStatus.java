package com.example.myconnect.entity.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_status")
@Getter
@Setter
@NoArgsConstructor
public class UserStatus {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatusType status = UserStatusType.OFFLINE;

    @Column(name = "last_seen_at", nullable = false)
    private LocalDateTime lastSeenAt;

    public UserStatus(User user, UserStatusType status) {
        this.user = user;
        this.userId = user.getId();
        this.status = status;
    }
}