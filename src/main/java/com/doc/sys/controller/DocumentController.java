package com.doc.sys.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.doc.sys.dto.DocumentResponse;
import com.doc.sys.entity.Document;
import com.doc.sys.service.DocumentService;
import com.doc.sys.service.S3Service;

@RestController
@RequestMapping("/api")
public class DocumentController {

	@Autowired
	private DocumentService docService;
	
	@Autowired
	private S3Service s3Service;
	
	@PostMapping("/upload") //postman: post form-data: key: file ,value: File , select file: select required file to upload -> send
	public ResponseEntity<Document> upload(@RequestParam("file") MultipartFile file){
		return ResponseEntity.ok(docService.uploadDocument(file));
	}
	
	@GetMapping("/getAllDocs")
	public List<DocumentResponse> getAll(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size) {
		 Page<Document> docs = docService.getAllDocuments(PageRequest.of(page, size));
		 return docs.stream().map(doc -> {
			String url = s3Service.generatePresignedUrl(doc.getS3Url());
			return new DocumentResponse(doc, url);
		}).toList();
	}
}
