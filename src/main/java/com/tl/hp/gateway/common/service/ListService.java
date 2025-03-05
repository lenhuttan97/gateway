package com.tl.hp.gateway.common.service;

import reactor.core.publisher.Mono;

public interface ListService<Out, In> {
    Mono<Out> list(In in);
}
