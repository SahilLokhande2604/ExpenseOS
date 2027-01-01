package com.expenseos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class ContextMemberId implements Serializable {

    @Column(name = "context_id")
    private String contextId;

    @Column(name = "user_id")
    private String userId;

}