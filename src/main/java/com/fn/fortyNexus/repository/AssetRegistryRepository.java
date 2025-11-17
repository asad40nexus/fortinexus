package com.fn.fortyNexus.repository;

import com.fn.fortyNexus.entity.AssetRegistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetRegistryRepository extends JpaRepository<AssetRegistry, Long> {
}