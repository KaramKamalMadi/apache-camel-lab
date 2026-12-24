package com.training_labs.apache_camel_lab;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class TimerRouteBuilder extends RouteBuilder {

	@Override
	public void configure() throws Exception {
		from("timer:first-timer").setBody().constant("Hello World").log("${body}");
	}



}

