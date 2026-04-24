package com.doc.sys.dto;

import com.doc.sys.entity.Document;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class DocumentResponse {
	private Document doc;
	private String url;
}
