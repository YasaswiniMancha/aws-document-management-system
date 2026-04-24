package com.doc.sys.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.doc.sys.entity.Document;
import com.doc.sys.repository.DocumentRepository;

@Service
public class DocumentService {
	
	@Autowired
	private DocumentRepository docRepo;

	@Autowired
	private S3Service s3Service;

	public Document uploadDocument(MultipartFile mpFile) {
		String s3Url = s3Service.uploadFile(mpFile);
		Document doc = new Document();
		doc.setFileName(mpFile.getOriginalFilename());
		doc.setFileType(mpFile.getContentType());
		doc.setS3Url(s3Url);
		doc.setUploadedAt(LocalDateTime.now());
		return docRepo.save(doc);
	}
	
	public Page<Document> getAllDocuments(Pageable pageable){
		return docRepo.findAll(pageable);
	}
	
}
