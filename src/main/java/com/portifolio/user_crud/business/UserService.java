package com.portifolio.user_crud.business;

import com.portifolio.user_crud.infrastructure.entities.User;
import com.portifolio.user_crud.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository){
        this.repository = repository;
    }

    public void saveUser(User user) {
        repository.saveAndFlush(user);
    }
    public User findUserByEmail(String email){
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Esse email não corresponde a nenhum usuário")
        );
    }
    public void deleteUserByEmail(String email){
        repository.deleteByEmail(email);
    }

    public void updateUserById(Integer id, User user){
        User userEntity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Esse ID não corresponde a nenhum usuário")
        );

        User updatedUser = User.builder()
                .email(user.getEmail() != null ? user.getEmail() : userEntity.getEmail())
                .name(user.getName() != null ? user.getName() : userEntity.getName())
                .id(userEntity.getId())
                .build();

        repository.saveAndFlush(updatedUser);
    }

    public void updateUserByEmail(String email, User user){
        User userEntity = findUserByEmail(email);

        User updatedUser = User.builder()
                .email(userEntity.getEmail())
                .name(user.getName() != null ? user.getName() : userEntity.getName())
                .id(userEntity.getId())
                .build();

        repository.saveAndFlush(updatedUser);
    }
}
