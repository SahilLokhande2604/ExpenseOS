package com.expenseos.entity;

import com.expenseos.enums.ContextMemberRole;
import com.expenseos.enums.MembershipStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "context_member")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContextMember {

    @EmbeddedId
    private ContextMemberId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("contextId")
    @JoinColumn(name = "context_id")
    private FinancialContext context;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private AppUser user;

    @Column(name = "alias_name", length = 100)
    private String aliasName;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 20)
    private ContextMemberRole role;

    @Enumerated(EnumType.STRING)
    @Column(name = "membership_status", nullable = false, length = 20)
    private MembershipStatus membershipStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "added_by", nullable = false)
    private AppUser addedBy;

    @Column(name = "joined_at", nullable = false)
    private LocalDateTime joinedAt;

}