package com.doc.sys.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

/**
 * Configuration class for AWS S3 client
 *
 * This class is responsible for:
 * 1. Creating and configuring the AmazonS3 client
 * 2. Making it available as a Spring Bean
 *
 * Think of this like:
 * "Central place where AWS connection is initialized"
 */
@Configuration
public class S3Config {
	
	@Value("${aws.region}")
	private String region;
	
    /**
     * Creates AmazonS3 bean
     *
     * Spring will:
     * - Call this method once at startup
     * - Store the returned object in ApplicationContext
     * - Inject it wherever needed (@Autowired)
     *
     * @return AmazonS3 client instance
     */
    @Bean
    public AmazonS3 amazonS3() {
    	
        return AmazonS3ClientBuilder.standard()

                // AWS region where your S3 bucket exists
                // Example: ap-south-1 = Mumbai
                .withRegion(region)

                /**
                 * Credential handling:
                 *
                 * In EC2:
                 * → Uses IAM Role automatically (BEST PRACTICE)
                 *
                 * In Local:
                 * → Uses ~/.aws/credentials file
                 *
                 * DO NOT hardcode access keys here ❌
                 */
                .build();
    }
}