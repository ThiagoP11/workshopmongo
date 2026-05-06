package br.com.devsuperior.workshopmongo.services;

import br.com.devsuperior.workshopmongo.models.dto.PostDTO;
import br.com.devsuperior.workshopmongo.models.dto.UserDTO;
import br.com.devsuperior.workshopmongo.models.entities.Post;
import br.com.devsuperior.workshopmongo.models.entities.User;
import br.com.devsuperior.workshopmongo.repositories.PostRepository;
import br.com.devsuperior.workshopmongo.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.format.DateTimeParseException;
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
        List<Post> posts = postRepository.searchTitle(text);
        return posts.stream().map(PostDTO::new).collect(Collectors.toList());
    }

    public List<PostDTO> fullSearch(String text, String start, String end) {
        Instant startMoment = convertMoment(start, Instant.ofEpochMilli(0L));
        Instant endMoment = convertMoment(end, Instant.now());

        List<Post> posts = postRepository.fullSearch(text, startMoment, endMoment);
        return posts.stream().map(PostDTO::new).collect(Collectors.toList());
    }

    public Instant convertMoment(String originalString, Instant alternative) {
        try {
            return Instant.parse(originalString);
        }catch (DateTimeParseException e) {
            return alternative;
        }
    }

}
