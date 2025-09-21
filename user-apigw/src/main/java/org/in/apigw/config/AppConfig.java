package org.in.apigw.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	
	@Bean
	public RouteLocator customeRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes().route("user-registration",r->r.path("/employee")
				.and().method("POST")
				.uri("http://host.docker.internal:9090"))
				
				.route("user-read-single-record",r->r.path("/getemployee/**")
						.and().method("GET")
						.uri("http://host.docker.internal:9091"))
				.build();
	}
}
