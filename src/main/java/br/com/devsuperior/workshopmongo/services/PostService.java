package br.com.devsuperior.workshopmongo.services;

import br.com.devsuperior.workshopmongo.models.dto.PostDTO;
import br.com.devsuperior.workshopmongo.models.dto.UserDTO;
import br.com.devsuperior.workshopmongo.models.entities.Post;
import br.com.devsuperior.workshopmongo.models.entities.User;
import br.com.devsuperior.workshopmongo.repositories.PostRepository;
import br.com.devsuperior.workshopmongo.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;


    public PostDTO findById(String id) {
        Post entity = getEntityById(id);
        return new PostDTO(entity);
    }

    private Post getEntityById(String id) {
        Optional<Post> result = postRepository.findById(id);
        return result.orElseThrow(() -> new ResourceNotFoundException("Objeto não encontrado"));
    }

    public List<PostDTO> findByTitle(String text) {
        List<Post> posts = postRepository.findByTitleContainingIgnoreCase(text);
        return posts.stream().map(PostDTO::new).collect(Collectors.toList());
    }

}
