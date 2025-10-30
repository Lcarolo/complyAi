package com.mb.complyai.repository;

import com.mb.complyai.model.PiiRule;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Repository interface for persisting and retrieving {@link PiiRule}
 * Extending {@link MongoRepository} provides CRUD
 * operations and query derivation based on method names.
 */
public interface PiiRulesRepository extends MongoRepository<PiiRule, String> {
    // Additional query methods can be defined here if needed.
}
