package com.doc.sys.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.doc.sys.entity.Document;

@Repository
public interface DocumentRepository extends JpaRepository<Document, UUID>{	
}
