
package com.ecommerce.eurekaa.service;

import java.net.SocketTimeoutException;

import org.springframework.http.HttpMethod;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

@Service
public class TestService {

	@Retryable(value = ResourceAccessException.class, maxAttempts = 3, backoff = @Backoff(delay = 1000))
	public String callCalleeService() {

		SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
		factory.setConnectTimeout(20000); // connection timeout
		factory.setReadTimeout(10000); // socket/read timeout

		RestTemplate restTemplate = new RestTemplate(factory);

		try {
			return restTemplate.exchange("http://localhost:8081/calculator/add", HttpMethod.GET, null, String.class)
					.getBody();

		} catch (ResourceAccessException ex) {

			// Optional logging (retry will still happen)
			if (ex.getCause() instanceof SocketTimeoutException) {
				System.out.println("🔥 Socket timeout, retrying...");
			} else {
				System.out.println("🔥 Connection issue, retrying...");
			}

			throw ex; // 🔑 MUST rethrow for retry
		}
	}
}
