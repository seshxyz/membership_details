package com.thiscompany.membership_details.service.authentication;

import com.fasterxml.jackson.databind.JsonNode;
import com.thiscompany.membership_details.config.KeycloakProperties;
import com.thiscompany.membership_details.controller.dto.AuthenticationResponse;
import com.thiscompany.membership_details.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;


@Service
@RequiredArgsConstructor
public class AuthenticationService {

	private final RestClient restClient;
	private final KeycloakProperties keycloakProperties;
	private final static String TOKEN_NODE = "access_token";

	public AuthenticationResponse getAccessToken(String username, String password) {
		MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
		body.add("grant_type", keycloakProperties.getGrantType());
		body.add("client_id", keycloakProperties.getClientId());
		body.add("client_secret", keycloakProperties.getClientSecret());
		body.add("username", username);
		body.add("password", password);

		JsonNode node = restClient.post()
							.uri(keycloakProperties.getRealmTokenUri())
							.contentType(MediaType.APPLICATION_FORM_URLENCODED)
							.body(body)
							.retrieve().toEntity(JsonNode.class).getBody();

		node = node.get(TOKEN_NODE);
		if(node == null) {
			throw new NotFoundException("param.not_found", new Object[]{TOKEN_NODE});
		}
		return new AuthenticationResponse(node.asText());
	}
}
