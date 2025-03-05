package com.tl.hp.gateway.common.service;

import reactor.core.publisher.Mono;

public interface CreateService<Out, In> {
    Mono<Out> create(In in);
}
