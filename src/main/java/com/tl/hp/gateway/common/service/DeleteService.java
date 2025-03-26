package com.tl.hp.gateway.common.service;

import reactor.core.publisher.Mono;

public interface DeleteService<Out, In> {
    Mono<Out> delete(In in);
}
