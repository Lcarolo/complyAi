package com.mb.complyai.repository;

import com.mb.complyai.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for persisting {@link AuditLog} entities in
 * PostgreSQL.  Extending {@link JpaRepository} provides a complete set
 * of CRUD operations out of the box.
 */
public interface AuditRepository extends JpaRepository<AuditLog, Long> {
    // Additional query methods can be defined here if needed.
}
