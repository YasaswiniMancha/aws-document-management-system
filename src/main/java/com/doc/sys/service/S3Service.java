package com.doc.sys.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.HttpMethod;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;

@Service
public class S3Service {

	@Autowired
	private AmazonS3 s3;
	
	@Value("${aws.s3.bucket}")
	private String bucketName;
	
	
	/* Enables users or clients (e.g., in a browser) to upload or download files directly from S3 without having their own AWS security keys.
	The URLs automatically expire, providing a security feature that reduces risk. 
	Clients can interact directly with S3 rather than passing data through your application backend, saving server bandwidth and memory. 
	Allows temporary access to objects in a private bucket without changing the bucket to public. */
	public String generatePresignedUrl(String fileUrl) { 
		String key = fileUrl.substring(fileUrl.lastIndexOf("/")+1);
		Date expiration = new Date();
		long expireInMillis = expiration.getTime()+(1000*60*5); //5 minute
		expiration.setTime(expireInMillis);
		
		GeneratePresignedUrlRequest request =
				new GeneratePresignedUrlRequest(bucketName, key)
				.withMethod(HttpMethod.GET)
				.withExpiration(expiration);
		return s3.generatePresignedUrl(request).toString();
		// return s3.generatePresignedUrl(bucketName, key, expiration, HttpMethod.GET).toString();

	}
	
	public String uploadFile(MultipartFile mpFile) { 
		String fileName = System.currentTimeMillis() + "_" + mpFile.getOriginalFilename();
		try {
			File convertedFile = convertMultipartToFile(mpFile);
			s3.putObject(new PutObjectRequest(bucketName, fileName, convertedFile));
			convertedFile.delete();
			return s3.getUrl(bucketName, fileName).toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("File upload failed");
		}
	}

	private File convertMultipartToFile(MultipartFile mpFile) throws IOException {
		File convertedFile = new File(mpFile.getOriginalFilename());
		FileOutputStream fos = new FileOutputStream(convertedFile);
		fos.write(mpFile.getBytes());
		fos.close();
		return convertedFile;
	}
}
