
package com.tl.hp.gateway.common.nextcloud.entry;

import java.util.List;

public record NextCloudOcs_listData(
        NextCloudMeta meta,
        List<NextCloudData> data
) {
}
