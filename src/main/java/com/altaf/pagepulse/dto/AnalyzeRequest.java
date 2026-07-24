package com.altaf.pagepulse.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class AnalyzeRequest {
	
	@NotBlank(message = "URL is required")
	private String url;
	
	
}
