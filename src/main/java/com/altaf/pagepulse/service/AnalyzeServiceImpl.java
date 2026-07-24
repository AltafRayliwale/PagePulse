package com.altaf.pagepulse.service;

import com.altaf.pagepulse.dto.AnalyzeResponse;
import org.jsoup.Connection;
import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


@Service
public class AnalyzeServiceImpl implements AnalyzeService {


	@Override
	public AnalyzeResponse analyze(String url) {

	    try {

	        long start = System.currentTimeMillis();

	        Document document = Jsoup.connect(url)
	                .userAgent("Mozilla/5.0")
	                .header("Accept-Language", "en-US,en;q=0.9")
	                .followRedirects(true)
	                .timeout(10000)
	                .get();

	        long end = System.currentTimeMillis();

	        int status = 200;

	        String title = document.title();

	        Element meta = document.selectFirst("meta[name=description]");
	        String metaDescription = meta != null ? meta.attr("content") : "Not Available";

	        int h1Count = document.select("h1").size();

	        int imagesWithoutAlt = document.select("img:not([alt]), img[alt='']").size();

	        String text = document.body() != null ? document.body().text() : "";
	        int wordCount = text.isBlank() ? 0 : text.split("\\s+").length;

	        return new AnalyzeResponse(
	                status,
	                end - start,
	                title,
	                metaDescription,
	                h1Count,
	                imagesWithoutAlt,
	                wordCount
	        );

	    } catch (Exception e) {
	        throw new RuntimeException("Unable to analyze URL: " + e.getMessage(), e);
	    }
	}
}