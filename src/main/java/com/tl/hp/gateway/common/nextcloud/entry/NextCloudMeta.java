package com.tl.hp.gateway.common.nextcloud.entry;

public record NextCloudMeta(
        String status,
        Integer statuscode,
        String message,
        String totalitems,
        String itemsperpage
) {
}
