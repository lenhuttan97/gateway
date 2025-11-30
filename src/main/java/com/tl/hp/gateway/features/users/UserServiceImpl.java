package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.common.exception.detail.AuthenticationException;
import com.tl.hp.gateway.common.exception.detail.BadRequestException;
import com.tl.hp.gateway.common.exception.detail.ResourceNotFoundException;
import com.tl.hp.gateway.common.nextcloud.NextcloudService;
import com.tl.hp.gateway.common.nextcloud.entry.NextCloudData;
import com.tl.hp.gateway.config.security.SecurityPasswordEncoder;
import com.tl.hp.gateway.features.user_files.UserFile;
import com.tl.hp.gateway.features.user_files.UserFileRepository;
import com.tl.hp.gateway.features.users.dao.UserDao;
import com.tl.hp.gateway.features.users.dto.command.ChangePasswordUserCommand;
import com.tl.hp.gateway.features.users.dto.command.CreateUserCommand;
import com.tl.hp.gateway.features.users.dto.command.ListAllUserCommand;
import com.tl.hp.gateway.features.users.dto.command.UpdateUserCommand;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.GetPasswordUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.UpdateUserEntry;
import com.tl.hp.gateway.features.users.dto.response.RetrieveUserResponse;
import com.tl.hp.gateway.features.users.user_info.UserInfo;
import com.tl.hp.gateway.features.users.user_info.UserInfoRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

import static com.tl.hp.gateway.features.user_files.common.FileType.AVATAR;
import static com.tl.hp.gateway.features.user_files.common.FileType.BACKGROUND;
import static java.util.Objects.isNull;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper mapper;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserDao userDao;
    @Autowired
    private SecurityPasswordEncoder passwordEncoder;
    @Autowired
    private UserInfoRepository userInfoRepository;
    @Autowired
    private UserFileRepository userFileRepository;
    @Autowired
    private NextcloudService nextcloudService;

    @Override
    public Mono<CreateUserEntry> create(CreateUserCommand createUserCommand) {
        return Mono.just(createUserCommand)
                .publishOn(Schedulers.boundedElastic())
                .map(cmd -> {
                    if (userRepository.isExistUsername(cmd.getUsername())) {
                        throw new BadRequestException("Username Is Exist!");
                    }

                    if (userRepository.isExistEmail(cmd.getEmail())) {
                        throw new BadRequestException("Email Is Exist!");
                    }

                    return mapper.map(userRepository.save(User.builder()
                            .username(cmd.getUsername())
                            .password(cmd.getPassword())
                            .roles(cmd.getRoles())
                            .email(cmd.getEmail())
                            .build()));
                })
                .doOnSuccess(e -> userRepository.findByUsername(e.getUsername())
                        .ifPresent(user -> userInfoRepository.save(UserInfo.builder().user(user).build()))
                );
    }

    @Override
    public Mono<UpdateUserEntry> update(UpdateUserCommand updateUserCommand) {
        return Mono.just(updateUserCommand)
                .publishOn(Schedulers.boundedElastic())
                .map(c -> {
                    User user = userRepository.findByUsername(c.getUsername())
                            .orElseThrow(() -> new ResourceNotFoundException("User"));

                    UserInfo userInfo = userInfoRepository.findByUsername(c.getUsername())
                            .orElseThrow(() -> new ResourceNotFoundException("User Info"));

                    user.setEmail(c.getEmail());
                    userInfo.setFirstName(c.getFirstName());
                    userInfo.setLastName(c.getLastName());
                    userInfo.setReferName(c.getRefName());
                    if (!isNull(c.getPhone()) && !StringUtils.isNumeric(c.getPhone())) {
                        throw new BadRequestException("Phone must number");
                    }
                    userInfo.setPhone(c.getPhone());
                    userInfo.setAddress(c.getAddress());
                    userInfo.setLanguage(c.getLanguage());
                    userInfo.setTheme(c.getTheme());

                    user = userRepository.save(user);
                    userInfo = userInfoRepository.save(userInfo);

                    return UpdateUserEntry.builder()
                            .email(user.getEmail())
                            .lastName(userInfo.getLastName())
                            .firstName(userInfo.getFirstName())
                            .phone(userInfo.getPhone())
                            .address(userInfo.getAddress())
                            .refName(userInfo.getReferName())
                            .language(userInfo.getLanguage())
                            .theme(userInfo.getTheme())
                            .build();
                });
    }

    public Mono<ListData<ListAllUserEntry>> list(ListAllUserCommand listAllUserCommand) {
        return Mono.just(listAllUserCommand)
                .publishOn(Schedulers.boundedElastic())
                .map(c -> {
                    int page = 0;
                    int size = Integer.MAX_VALUE;
                    if (c.getPage() >= 0 && c.getSize() >= 0) {
                        page = c.getPage() * c.getSize();
                        size = c.getSize();
                    }

                    List<ListAllUserEntry> entries = userDao.listAll(
                            c.getUsername(),
                            c.getEmail(),
                            isNull(c.getEnable()) ? "" : c.getEnable().toString(),
                            "",
                            c.getFirstName(),
                            c.getLastName(),
                            c.getRefName(),
                            c.getPhone(),
                            c.getAddress(),
                            page, size
                    );

                    int total = userRepository.total(
                            c.getUsername(),
                            c.getEmail(),
                            isNull(c.getEnable()) ? "" : c.getEnable().toString(),
                            c.getFirstName(),
                            c.getLastName(),
                            c.getRefName(),
                            c.getPhone(),
                            c.getAddress()
                    );

                    return ListData.<ListAllUserEntry>builder()
                            .data(entries)
                            .total(total)
                            .build();
                });
    }

    @Override
    public Mono<RetrieveUserResponse> retrieves(ListAllUserCommand command) {
        return Mono.just(command)
                .publishOn(Schedulers.boundedElastic())
                .map(c -> {
                    RetrieveUserResponse response = new RetrieveUserResponse();
                    User user = userRepository.findByUsername(c.getUsername())
                            .orElseThrow(() -> new ResourceNotFoundException("User"));

                    response.setId(user.getId());
                    response.setUsername(user.getUsername());
                    response.setEmail(user.getEmail());
                    response.setIsEnable(user.getIsEnable());
                    response.setCreatedAt(user.getCreatedAt());
                    response.setLastLogin(user.getLastLogin());

                    UserInfo userInfo = userInfoRepository.findByUsername(c.getUsername())
                            .orElseThrow(() -> new ResourceNotFoundException("User Info"));

                    response.setFirstName(userInfo.getFirstName());
                    response.setLastName(userInfo.getLastName());
                    response.setRefName(userInfo.getReferName());
                    response.setPhone(userInfo.getPhone());
                    response.setAddress(userInfo.getAddress());
                    response.setLanguage(userInfo.getLanguage());
                    response.setTheme(userInfo.getTheme());

                    List<UserFile> userFiles = userFileRepository.findActiveBy(c.getUsername());
                    for (UserFile file: userFiles){
                        try{
                            NextCloudData cloudData = nextcloudService.getFileUrl(file.getFilePath(), file.getFileName(), file.getShareId());
                            if (file.getType().equals(AVATAR)){
                                response.setAvatarUrl(String.format("%s/download", cloudData.url()));
                            }

                            if (file.getType().equals(BACKGROUND)){
                                response.setBackgroundUrl(String.format("%s/download", cloudData.url()));
                            }

                            if (!cloudData.id().equals(file.getShareId())){
                                file.setShareToken(cloudData.token());
                                file.setShareId(cloudData.id());
                                userFileRepository.save(file);
                            }
                        } catch (Exception ex){
                            log.info("Cannot get file url for user {} file {}", c.getUsername(), file.getId());
                            log.info("error: {}", ex.getMessage());
                        }

                    }

                    return response;
                });
    }

    @Override
    public Mono<GetPasswordUserEntry> getPassword(String username) {
        return Mono.just(username)
                .publishOn(Schedulers.boundedElastic())
                .map(u -> {
                    User user = userRepository.findByUsername(u)
                            .orElseThrow(() -> new ResourceNotFoundException("User"));
                    return GetPasswordUserEntry.builder()
                            .username(user.getUsername())
                            .password(passwordEncoder.decode(user.getPassword()))
                            .lastUpdated(null)
                            .build();
                });
    }

    @Override
    public Mono<Void> changePassword(ChangePasswordUserCommand command) {
        return Mono.just(command)
                .publishOn(Schedulers.boundedElastic())
                .doOnNext(c -> {
                    User user = userRepository.findByUsername(c.getUsername())
                            .orElseThrow(() -> new AuthenticationException("Wrong username"));

                    if (!passwordEncoder.encode(c.getOldPassword()).equals(user.getPassword())) {
                        throw new AuthenticationException("Wrong password");
                    }

                    user.setPassword(passwordEncoder.encode(c.getNewPassword()));
                    userRepository.save(user);
                })
                .then();
    }

    @Override
    public Mono<Void> delete(String s) {
        return Mono.just(s)
                .publishOn(Schedulers.boundedElastic())
                .doOnNext(username -> userRepository.findByUsername(username)
                        .ifPresent(user -> {
                            user.setIsEnable(false);
                            userRepository.save(user);
                        }))
                .then();
    }
}
