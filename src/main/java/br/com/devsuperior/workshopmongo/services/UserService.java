package br.com.devsuperior.workshopmongo.services;

import br.com.devsuperior.workshopmongo.models.dto.PostDTO;
import br.com.devsuperior.workshopmongo.models.dto.UserDTO;
import br.com.devsuperior.workshopmongo.models.entities.Post;
import br.com.devsuperior.workshopmongo.models.entities.User;
import br.com.devsuperior.workshopmongo.repositories.UserRepository;
import br.com.devsuperior.workshopmongo.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<UserDTO> findAll() {
        List<User> list = userRepository.findAll();

        return list.stream().map(UserDTO::new).collect(Collectors.toList());
    }

    public UserDTO findById(String id) {
        User entity = getEntityById(id);
        return new UserDTO(entity);
    }

    private User getEntityById(String id) {
        Optional<User> result = userRepository.findById(id);
        return result.orElseThrow(() -> new ResourceNotFoundException("Objeto não encontrado"));
    }

    public UserDTO insert(UserDTO userDTO) {
        User user = new User();
        copyDtoToEntity(userDTO, user);
        User entity = userRepository.insert(user);

        return new UserDTO(entity);
    }

    public UserDTO update(String id, UserDTO userDTO) {
        User entity = getEntityById(id);
        copyDtoToEntity(userDTO, entity);
        entity = userRepository.save(entity);
        return new UserDTO(entity);

    }

    public void delete(String id) {
        getEntityById(id);
        userRepository.deleteById(id);
    }

    public List<PostDTO> getUserPosts(String id) {
        User user = getEntityById(id);
        return user.getPosts().stream().map(PostDTO::new).collect(Collectors.toList());
    }

    private void copyDtoToEntity(UserDTO userDTO, User user) {
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
    }


}
