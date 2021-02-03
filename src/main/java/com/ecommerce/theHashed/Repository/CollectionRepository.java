package com.ecommerce.theHashed.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.theHashed.model.Collection;

@Repository
public interface CollectionRepository extends JpaRepository<Collection, String> {

}
