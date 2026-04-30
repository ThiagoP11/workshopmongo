package br.com.devsuperior.workshopmongo.services;

import br.com.devsuperior.workshopmongo.models.dto.UserDTO;
import br.com.devsuperior.workshopmongo.models.entities.User;
import br.com.devsuperior.workshopmongo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<UserDTO> findAll() {
        List<User> list = userRepository.findAll();

        return list.stream().map(UserDTO::new).collect(Collectors.toList());
    }

}
