package com.expenseos.repository;

import com.expenseos.entity.ContextMember;
import com.expenseos.entity.ContextMemberId;
import com.expenseos.enums.MembershipStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContextMemberRepository
        extends JpaRepository<ContextMember, ContextMemberId> {

    /**
     * Find all members of a context.
     */
    List<ContextMember> findByContext_ContextId(
            String contextId
    );

    /**
     * Find all ACTIVE members of a context.
     */
    List<ContextMember> findByContext_ContextIdAndMembershipStatus(
            String contextId,
            MembershipStatus membershipStatus
    );

    /**
     * Find all contexts joined by a user.
     */
    List<ContextMember> findByUser_UserId(
            String userId
    );

    /**
     * Find a specific member of a context.
     */
    Optional<ContextMember> findByContext_ContextIdAndUser_UserId(
            String contextId,
            String userId
    );

    /**
     * Check whether the user belongs to the context.
     */
    boolean existsByContext_ContextIdAndUser_UserId(
            String contextId,
            String userId
    );

    List<ContextMember> findByUser_UserIdAndMembershipStatus(
            String userId,
            MembershipStatus membershipStatus
    );

    boolean existsByContext_ContextIdAndUser_UserIdAndMembershipStatus(
            String contextId,
            String userId,
            MembershipStatus membershipStatus
    );

    long countByContext_ContextIdAndMembershipStatus(
            String contextId,
            MembershipStatus membershipStatus
    );

    List<ContextMember> findByContext_ContextIdAndMembershipStatusOrderByJoinedAtAsc(
            String contextId,
            MembershipStatus membershipStatus
    );

    boolean existsByContextContextIdAndUserUserIdAndMembershipStatus(
            String contextId,
            String userId,
            MembershipStatus membershipStatus
    );

    // ---------------- Personal Context ----------------

    Optional<ContextMember> findByContextContextIdAndUserUserId(
            String contextId,
            String userId
    );

    boolean existsByContextContextIdAndUserUserId(
            String contextId,
            String userId
    );

    Optional<ContextMember> findByUserUserIdAndContextContextType(
            String userId,
            com.expenseos.enums.ContextType contextType
    );

    long countByContextContextIdAndMembershipStatus(
            String contextId,
            MembershipStatus membershipStatus
    );

}