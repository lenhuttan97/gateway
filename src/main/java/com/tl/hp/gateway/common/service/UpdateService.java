package com.tl.hp.gateway.common.service;

import reactor.core.publisher.Mono;

public interface UpdateService<Out, In> {
    Mono<Out> update(In in);
}
