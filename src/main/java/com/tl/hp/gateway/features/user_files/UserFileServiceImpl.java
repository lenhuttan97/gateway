package com.tl.hp.gateway.features.user_files;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.common.exception.detail.ResourceNotFoundException;
import com.tl.hp.gateway.common.nextcloud.NextcloudService;
import com.tl.hp.gateway.common.nextcloud.entry.NextCloudData;
import com.tl.hp.gateway.features.user_files.dto.commad.DeleteUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.ListAllUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.UpdateActiveFileUserCommand;
import com.tl.hp.gateway.features.user_files.dto.commad.UploadUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.entry.ListAllUserFileEntry;
import com.tl.hp.gateway.features.users.user_info.UserInfo;
import com.tl.hp.gateway.features.users.user_info.UserInfoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.ArrayList;
import java.util.List;

import static java.util.Objects.isNull;

@Service
@Slf4j
public class UserFileServiceImpl implements UserFileService {
    @Value("${nextcloud.userFile.path}")
    private String path;

    @Autowired
    private UserInfoRepository userInfoRepository;
    @Autowired
    private UserFileRepository userFileRepository;
    @Autowired
    private NextcloudService nextcloudService;

    @Override
    public Mono<Void> upload(UploadUserFileCommand command) {
        return Mono.just(command)
                .publishOn(Schedulers.boundedElastic())
                .doOnNext(c -> {
                    UserInfo userInfo = userInfoRepository.findByUsername(c.getUsername())
                            .orElseThrow(() -> new ResourceNotFoundException("User Info"));

                    String fileNameInput = c.getFile().filename().replaceAll("\\s", "-");
                    String fileName = String.format("%s-%s-%s-%s",
                            c.getType().name(),
                            c.getUsername(),
                            userFileRepository.countBy(c.getUsername()) + 1,
                            fileNameInput);

                    UserFile userFile = UserFile.builder()
                            .userInfo(userInfo)
                            .filePath(path)
                            .fileName(fileName)
                            .type(c.getType())
                            .fileType(c.getFileType())
                            .isActive(c.getIsActive())
                            .build();

                    nextcloudService.upload(path, fileName, c.getFile());
                    userFileRepository.save(userFile);
                })
                .then();
    }

    @Override
    public Mono<Void> delete(DeleteUserFileCommand command) {
        return Mono.just(command)
                .publishOn(Schedulers.boundedElastic())
                .doOnNext(c -> {
                    UserFile userFile = userFileRepository.findBy(c.getUsername(), c.getId())
                            .orElseThrow(() -> new ResourceNotFoundException("User File"));

                    nextcloudService.delete(userFile.getFilePath(), userFile.getFileName());
                    userFileRepository.delete(userFile);
                })
                .then();
    }

    @Override
    public Mono<ListData<ListAllUserFileEntry>> listAll(ListAllUserFileCommand command) {
        return Mono.just(command)
                .publishOn(Schedulers.boundedElastic())
                .map(c -> {
                    ListData<ListAllUserFileEntry> result = new ListData<ListAllUserFileEntry>();

                    Pageable pageRequest = PageRequest.of(c.getPage(), c.getSize());
                    Page<UserFile> userFilePage = userFileRepository.findAllBy(
                            pageRequest,
                            c.getUsername(),
                            isNull(c.getFileType()) ? null : c.getFileType().name(),
                            isNull(c.getFileContentType()) ? null : c.getFileContentType().name()
                    );

                    if (!userFilePage.hasContent()) {
                        return result;
                    }

                    List<UserFile> userFileUpdateToken = new ArrayList<>();
                    List<ListAllUserFileEntry> entries = userFilePage.getContent().stream()
                            .map(userFile -> {
                                NextCloudData cloudData = nextcloudService.getFileUrl(userFile.getFilePath(), userFile.getFileName(), userFile.getShareId());
                                if (!cloudData.id().equals(userFile.getShareId())) {
                                    userFile.setShareToken(cloudData.token());
                                    userFile.setShareId(cloudData.id());
                                    userFileUpdateToken.add(userFile);
                                }

                                return ListAllUserFileEntry.builder()
                                        .id(userFile.getId())
                                        .type(userFile.getType())
                                        .fileType(userFile.getFileType())
                                        .filename(userFile.getFileName())
                                        .url(String.format("%s/download", cloudData.url()))
                                        .isActive(userFile.getIsActive())
                                        .build();
                            })
                            .toList();

                    result.setData(entries);
                    result.setTotal((int) userFilePage.getTotalElements());
                    if (!userFileUpdateToken.isEmpty()) {
                        userFileRepository.saveAll(userFileUpdateToken);
                    }
                    return result;
                });
    }

    @Override
    public Mono<Void> updateActiveFileUser(UpdateActiveFileUserCommand command) {
        return Mono.just(command)
                .publishOn(Schedulers.boundedElastic())
                .doOnNext(c -> {
                    UserFile userFile = userFileRepository.findBy(c.getUsername(), c.getId())
                            .orElseThrow(() -> new ResourceNotFoundException("User File"));

                    userFileRepository.updateActiveBy(c.getUsername(), userFile.getType().name(), "", false);
                    userFileRepository.updateActiveBy(c.getUsername(), userFile.getType().name(), c.getId(), true);
                })
                .then();
    }
}
