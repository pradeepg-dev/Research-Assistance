package com.pradeep.reasearch.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pradeep.reasearch.entity.GeminiResponse;
import com.pradeep.reasearch.entity.ResearchRequest;

@Service
public class ResearchService {

	@Value("${gemini.api.url}")
	private String geminiApiUrl;
	@Value("${gemini.api.key}")
	private String geminiApiKey;

	private final WebClient webClient;
	private final ObjectMapper objectMapper;

	public ResearchService(WebClient.Builder webClientBuilder, ObjectMapper objectMapper) {
		this.webClient = webClientBuilder.build();
		this.objectMapper = objectMapper;
	}

	public String processRequest(ResearchRequest request) {
		// Building the prompt
		String prompt = buildPrompt(request);
		// Querying the AI model
		Map<String, Object> requestBody = Map.of("contents",
				new Object[] { Map.of("parts", new Object[] { Map.of("text", prompt) }) });

		String response = webClient.post().uri(geminiApiUrl + geminiApiKey) // full URL from properties
				.bodyValue(requestBody).retrieve().bodyToMono(String.class).block();

		// Parsing the response And Return the Response

		return extarctTextFromResponse(response);
	}

	private String buildPrompt(ResearchRequest request) {
		StringBuilder prompt = new StringBuilder();
		switch (request.getOperation()) {
		case "summarize":
			prompt.append("Summarize this text in short, easy-to-read points");
			break;
		case "suggest":
			prompt.append("Based on the follolwing content,suggest related topic for further reading");
			break;
		default:
			throw new IllegalArgumentException("Unknow Operation");

		}
		prompt.append(request.getContent());
		return prompt.toString();
	}

	private String extarctTextFromResponse(String response) {

		try {
			GeminiResponse geminiResponse = objectMapper.readValue(response, GeminiResponse.class);
			if (geminiResponse.getCandidates() != null && !geminiResponse.getCandidates().isEmpty()) {
				GeminiResponse.Candidate firstCandidate = geminiResponse.getCandidates().get(0);
				if (firstCandidate.getContent() != null && firstCandidate.getContent().getParts() != null
						&& !firstCandidate.getContent().getParts().isEmpty()) {
					return firstCandidate.getContent().getParts().get(0).getText();
				}
			}
			return "No content found in response";

		} catch (Exception e) {
			return "Error Parsing : " + e.getMessage();
		}

	}
}
