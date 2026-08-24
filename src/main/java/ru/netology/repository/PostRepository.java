package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostRepository {
  Map<Long, Post> repositoryMap = new ConcurrentHashMap<>();
  static AtomicLong counterId = new AtomicLong(0);
  public Collection<Post> all() {
    return repositoryMap.values();
  }

  public Optional<Post> getById(long id) {
    return Optional.ofNullable(repositoryMap.get(id));
  }

  public Post save(Post post) {
    if (post.getId() == 0) {
      counterId.getAndIncrement();
      repositoryMap.put(counterId.get(), new Post(counterId.get(), post.getContent()));
      return repositoryMap.get(counterId.get());
    } else if (repositoryMap.containsKey(post.getId())) {
      repositoryMap.remove(post.getId());
      repositoryMap.put(post.getId(), new Post(post.getId(), post.getContent()));
      return repositoryMap.get(post.getId());
    } else {
        throw new NotFoundException();
    }
  }

  public void removeById(long id) {
    repositoryMap.remove(id);
  }
}
