package com.hello.api.handler;

import com.hello.api.vm.HelloResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class HelloHandler {

    private final String host;

    public Mono<ServerResponse> sayHello(ServerRequest request) {
        return ServerResponse.ok().body(Mono.just(new HelloResponse(String.format("Hello from [%s]",host))), HelloResponse.class);
    }
}
