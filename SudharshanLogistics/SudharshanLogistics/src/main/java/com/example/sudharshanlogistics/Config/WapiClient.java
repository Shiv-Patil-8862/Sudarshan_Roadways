// package com.example.sudharshanlogistics.Config;

// import org.springframework.http.MediaType;
// import org.springframework.stereotype.Component;
// import org.springframework.web.reactive.function.BodyInserters;
// import org.springframework.web.reactive.function.client.WebClient;

// import lombok.extern.slf4j.Slf4j;
// import reactor.core.publisher.Mono;

// @Component
// @Slf4j
// public class WapiClient {

// private final WebClient webClient;
// private final WapiProperties props;

// public WapiClient(WapiProperties props) {
// this.props = props;
// this.webClient = WebClient.builder()
// .baseUrl(props.getBaseUrl() != null ? props.getBaseUrl() : "")
// .build();
// }

// /**
// * Sends a text message. Adjust JSON fields to match your WAPI provider's
// * contract.
// *
// * @param phone E.164 or provider-expected number (no "+" usually, e.g.
// * 919876543210)
// * @param message message body
// * @return provider response body as String (reactor Mono)
// */
// public Mono<String> sendMessage(String phone, String message) {
// // default JSON payload many services accept; adapt if your provider differs
// var payload = new java.util.HashMap<String, Object>();
// payload.put("phone", phone);
// payload.put("body", message);

// // If provider expects token as query param (e.g. ?token=abcd), include it:
// String uri = props.getSendEndpoint();
// if (props.getToken() != null && !props.getToken().isBlank()) {
// // if token should be a query param; adjust if your provider wants header or
// // different key
// if (!uri.contains("?")) {
// uri = uri + "?token=" + props.getToken();
// } else {
// uri = uri + "&token=" + props.getToken();
// }
// }

// log.debug("WapiClient: POST {} payload={}", uri, payload);
// return webClient.post()
// .uri(uri)
// .contentType(MediaType.APPLICATION_JSON)
// .body(BodyInserters.fromValue(payload))
// .retrieve()
// .bodyToMono(String.class)
// .doOnError(e -> log.error("WapiClient sendMessage error", e));
// }
// }
