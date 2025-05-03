package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.common.exception.detail.AuthenticationException;
import com.tl.hp.gateway.common.exception.detail.BadRequestException;
import com.tl.hp.gateway.common.exception.detail.ResourceNotFoundException;
import com.tl.hp.gateway.config.security.SecurityPasswordEncoder;
import com.tl.hp.gateway.features.users.common.UserSetting;
import com.tl.hp.gateway.features.users.dao.UserDao;
import com.tl.hp.gateway.features.users.dto.command.*;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.GetPasswordUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.UpdateUserEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

import static java.util.Objects.isNull;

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
                            .nickname(cmd.getNickname())
                            .build()));
                });
    }

    @Override
    public Mono<UpdateUserEntry> update(UpdateUserCommand updateUserCommand) {
        return Mono.just(updateUserCommand)
                .publishOn(Schedulers.boundedElastic())
                .map(c -> {
                    User user = userRepository.findByUsername(c.getUsername())
                            .orElseThrow(() -> new ResourceNotFoundException("User"));

                    user.setEmail(c.getEmail());
                    user.setNickname(c.getNickname());

                    user = userRepository.save(user);
                    return UpdateUserEntry.builder()
                            .email(user.getEmail())
                            .nickname(user.getNickname())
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
                            c.getNickname(),
                            c.getEmail(),
                            isNull(c.getEnable()) ? "" : c.getEnable().toString(),
                            "",
                            page, size
                    );

                    int total = userRepository.total(
                            c.getUsername(),
                            c.getNickname(),
                            c.getEmail(),
                            isNull(c.getEnable()) ? "" : c.getEnable().toString()
                    );

                    return ListData.<ListAllUserEntry>builder()
                            .data(entries)
                            .total(total)
                            .build();
                });
    }

    @Override
    public Mono<User> retrieves(ListAllUserCommand command) {
        return Mono.just(command)
                .publishOn(Schedulers.boundedElastic())
                .map(c -> userRepository.findByUsername(c.getUsername())
                        .orElseThrow(() -> new ResourceNotFoundException("User")));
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
    public Mono<UserSetting> updateSetting(UpdateSettingUserCommand command) {
        return Mono.just(command)
                .publishOn(Schedulers.boundedElastic())
                .map(c -> {
                    User user = userRepository.findByUsername(c.getUsername())
                            .orElseThrow(() -> new ResourceNotFoundException("Username"));

                    UserSetting setting = user.getUserSetting();
                    if (isNull(setting)){
                        setting = new UserSetting();
                    }
                    setting.setLanguage(c.getLanguage());
                    setting.setTheme(c.getTheme());

                    user.setUserSetting(setting);
                    user = userRepository.save(user);

                    return UserSetting.builder()
                            .theme(user.getUserSetting().getTheme())
                            .language(user.getUserSetting().getLanguage())
                            .build();
                });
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
