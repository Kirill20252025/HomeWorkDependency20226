package ru.netology.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.controller.PostController;
import ru.netology.repository.PostRepository;
import ru.netology.repository.PostRepositoryStubImpl;
import ru.netology.service.PostService;

@Configuration
public class JavaConfig {
  @Bean
  // название метода - название бина
  public PostController postController() {
    // вызов метода и есть DI
    return new PostController(postService());
  }

  @Bean
  public PostService postService() {
    return new PostService(postRepository());
  }

  @Bean
  public PostRepository postRepository() {
    return new PostRepositoryStubImpl();
  }
}
package ru.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ru.spring.service.PostService;
import ru.spring.repository.PostRepository;
import ru.spring.controller.PostController;

@Configuration
public class AppConfig {

    @Bean
    public PostRepository postRepository() {
        return new PostRepository();
    }

    @Bean
    public PostService postService(PostRepository repository) {
        return new PostService(repository);
    }

    @Bean
    public PostController postController(PostService service) {
        return new PostController(service);
    }
}