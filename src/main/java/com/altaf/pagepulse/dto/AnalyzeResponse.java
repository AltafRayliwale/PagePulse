package com.altaf.pagepulse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AnalyzeResponse {

	private int status;
	private long responseTime;
	private String title;
	private String metaDescription;
    private int h1Count;
    private int imagesWithoutAlt;
    private int wordCount;
	
}
