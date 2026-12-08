package br.com.user.controller;


import br.com.user.dto.UserDto;
import br.com.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private  final UserService userService;


    @PostMapping
    public ResponseEntity<UserDto>createUser(@RequestBody @Valid UserDto userDto){
        var user = userService.createUser(userDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(user.getId()).toUri();
        return ResponseEntity.created(uri).body(user);

    }

    @GetMapping
    public ResponseEntity<Page<UserDto>>findAllUsers(Pageable pageable){
        Page<UserDto> users = userService.findAllUsers(pageable);
        return ResponseEntity.ok(users);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDto>userById(@PathVariable UUID id){
        return ResponseEntity.ok(userService.userById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<UserDto>updateUser(@PathVariable UUID id,@RequestBody @Valid UserDto userDto){
        return ResponseEntity.ok(userService.updateUser(id, userDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteUser(@PathVariable UUID id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
