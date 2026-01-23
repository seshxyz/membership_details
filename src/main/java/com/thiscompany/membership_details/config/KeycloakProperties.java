package com.thiscompany.membership_details.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Setter
@Getter
@ConfigurationProperties(prefix = "keycloak")
public class KeycloakProperties {

	private String id;
	private String host;
	private String port;
	private String grantType;
	private String clientId;
	private String clientSecret;
	private String oidcPath;

	public String getHostPath(){
		return "http://"+host+":"+port;
	}

	public String getRealmTokenUri() {
		return getHostPath() + oidcPath + "/token";
	}
}
