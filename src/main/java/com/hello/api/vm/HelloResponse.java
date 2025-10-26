package com.hello.api.vm;

import java.io.Serializable;

public record HelloResponse(String message) implements Serializable {
}
