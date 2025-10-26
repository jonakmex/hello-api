package com.hello.api.handler;

import com.hello.api.vm.HelloResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

public class HelloHandlerTest {
    @Test
    void sayHello_returnsHelloResponseWithHostTest() {
        HelloHandler handler = new HelloHandler("test");
        ReflectionTestUtils.setField(handler, "host", "test");

        RouterFunction<ServerResponse> rf = route(GET("/_test"), handler::sayHello);
        WebTestClient client = WebTestClient.bindToRouterFunction(rf).build();

        HelloResponse expected = new HelloResponse("Hello from [test]");

        client.get().uri("/_test")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
                .expectBody(HelloResponse.class)
                .isEqualTo(expected);
    }
}
