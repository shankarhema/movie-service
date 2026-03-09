//package com.hemadev.demo;
//
//import com.hemadev.demo.dtos.MovieDto;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Import;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.RequestEntity;
//import org.springframework.test.web.reactive.server.WebTestClient;
//
//import java.net.URI;
//import java.util.List;
//import java.util.TimeZone;
//
//@Import(TestcontainersConfiguration.class)
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//class MovieServiceApplicationTests {
//
//
//
////	@BeforeAll
////	static void setTz() {
////		System.setProperty("user.timezone", "UTC"); // or "Asia/Kolkata"
////		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
////	}
//
//
////	@Test
////	void allMovies() {
////		webTestClient.get().uri("/api/movies")
////				.exchange()
////				.expectStatus().isOk()
////				.expectBodyList(MovieDto.class);
////	}
//
//
////      @Autowired
////	private TestClient
////	@Test
////	void allMovies() {
////
////		var requestEntity=new RequestEntity<>(HttpMethod.GET, URI.create("/api/movies"));
////	var res=	this.template.exchange(requestEntity, new ParameterizedTypeReference<List<MovieDto>>() {
////		});
////		Assertions.assertNotNull(res.getBody());
////	}
//
//}
