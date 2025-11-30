package com.tl.hp.gateway.features.user_files;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.features.user_files.dto.commad.DeleteUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.ListAllUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.UpdateActiveFileUserCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.UploadUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.entry.ListAllUserFileEntry;
import reactor.core.publisher.Mono;

public interface UserFileService {
    Mono<Void> upload(UploadUserFileCommand command);

    Mono<Void> delete(DeleteUserFileCommand command);

    Mono<ListData<ListAllUserFileEntry>> listAll(ListAllUserFileCommand command);

    Mono<Void> updateActiveFileUser(UpdateActiveFileUserCommand command);
}
