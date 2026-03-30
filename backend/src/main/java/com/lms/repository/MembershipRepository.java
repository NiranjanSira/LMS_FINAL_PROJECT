package com.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lms.model.Membership;

public interface MembershipRepository extends JpaRepository<Membership, Long> {
}
