package com.tl.hp.gateway.features.user_files;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.features.user_files.common.FileContentType;
import com.tl.hp.gateway.features.user_files.common.FileType;
import com.tl.hp.gateway.features.user_files.dto.commad.DeleteUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.ListAllUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.UpdateActiveFileUserCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.UploadUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.response.ListAllUserFileResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import static com.tl.hp.gateway.common.ConstantURL.USER;
import static java.util.Objects.isNull;

@RestController
@RequestMapping(value = USER)
public class UserFileController {
    @Autowired
    private UserFileService service;
    @Autowired
    private UserFileMapper mapper;

    @PostMapping(value = "/files", consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    Mono<Void> upload(Authentication authentication,
                      @RequestPart("file_type") @Valid String typeString,
                      @RequestPart("file_content_type") @Valid String fileTypeString,
                      @RequestPart("file") @NotNull FilePart file) {

        FileType type = FileType.valueOf(typeString);
        if (isNull(type)){
            throw new IllegalArgumentException("Invalid file type");
        }

        FileContentType fileType = FileContentType.valueOf(fileTypeString);
        if (isNull(fileType)){
            throw new IllegalArgumentException("Invalid file content type");
        }


        UploadUserFileCommand command = mapper.map(authentication.getName(), type, fileType, false, file);
        return service.upload(command).then();
    }

    @DeleteMapping(value = "/files/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    Mono<Void> delete(Authentication authentication,
                      @PathVariable("id") String id) {
        DeleteUserFileCommand command = new DeleteUserFileCommand(authentication.getName(), id);
        return service.delete(command).then();
    }

    @GetMapping(value = "/files", produces = MediaType.APPLICATION_JSON_VALUE)
    Mono<ListData<ListAllUserFileResponse>> list(Authentication authentication,
                                                 @RequestParam(value = "file_type", required = false) FileType fileType,
                                                 @RequestParam(value = "file_content_type", required = false) FileContentType fileContentType,
                                                 @RequestParam(value = "page", defaultValue = "0") int page,
                                                 @RequestParam(value = "size", defaultValue = "30") int size) {
        ListAllUserFileCommand command = ListAllUserFileCommand.builder()
                .username(authentication.getName())
                .fileType(fileType)
                .fileContentType(fileContentType)
                .page(page)
                .size(size)
                .build();

        return service.listAll(command).map(mapper::map);
    }

    @PutMapping(value = "/files/{id}/active")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    Mono<Void> updateActiveFileUser(Authentication authentication,
                                    @PathVariable("id") String id) {
        UpdateActiveFileUserCommand command = new UpdateActiveFileUserCommand(authentication.getName(), id);
        return service.updateActiveFileUser(command).then();
    }
}
