package com.pradeep.reasearch.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pradeep.reasearch.entity.ResearchRequest;
import com.pradeep.reasearch.service.ResearchService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/research")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class ResearchController {

	@Autowired
	private ResearchService researchService;

	// http://localhost:8080/api/research/process
	@PostMapping("/process")
	public ResponseEntity<String> processRequest(@RequestBody ResearchRequest request) {
		String res = researchService.processRequest(request);
		return ResponseEntity.ok(res);
	}

}
