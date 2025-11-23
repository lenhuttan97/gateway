package com.tl.hp.gateway.common.nextcloud.entry;

import lombok.Builder;

@Builder
public record NextCloudData (
      String id,
      Integer share_type,
      String uid_owner,
      String displayname_owner,
      Integer permissions,
      Long stime,
      String token,
      String path,
      String item_type,
      String mimetype,
      String file_target,
      Long item_size,
      String password,
      String url
){
}
