package com.thiscompany.membership_details.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

public record AuthenticationRequest(

        @JsonProperty(required = true)
        @Pattern(regexp = "^[A-Za-z0-9_-]*$")
        @Length(min = 3, max = 24)
        String username,

        @JsonProperty(required = true)
        @Length(min = 3, max = 30)
        String password
) {
        @Override
        public String toString() {
                return "AuthenticationRequest{username='" + username + "', password=***" + '}';
        }
}
