package org.test.bookpub.controllers;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/v1/binary")
public class BinaryPayloadController {

	@GetMapping("/download-sample")
	public ResponseEntity<byte[]> downloadSample() {
		byte[] payload = "Sample raw binary content".getBytes(StandardCharsets.UTF_8);

		ContentDisposition disposition = ContentDisposition.attachment()
				.filename("sample.bin", StandardCharsets.UTF_8)
				.build();

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString()) // attachment; filename="sample.bin"
				.contentType(MediaType.APPLICATION_OCTET_STREAM)
				.contentLength(payload.length)
				.body(payload);
	}

	@PostMapping("/upload-raw")
	public ResponseEntity<String> uploadRaw(@RequestBody byte[] data) {
		return ResponseEntity.ok("Received " + data.length + " bytes.");
	}



}
