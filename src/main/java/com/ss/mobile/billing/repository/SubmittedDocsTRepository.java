package com.ss.mobile.billing.repository;

import com.ss.mobile.billing.model.SubmittedDocsTModal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubmittedDocsTRepository extends JpaRepository<SubmittedDocsTModal, Long> {
}
