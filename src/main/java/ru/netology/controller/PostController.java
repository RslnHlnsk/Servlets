package ru.netology.controller;

import com.google.gson.Gson;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;
import ru.netology.service.PostService;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.Reader;
import java.util.List;

public class PostController {
  private final PostService service;
  private final Gson gson = new Gson();

  public PostController(PostService service) {
    this.service = service;
  }

  public void all(HttpServletResponse resp) throws IOException {
    List<Post> posts = service.all();
    String json = gson.toJson(posts);
    resp.setContentType("application/json;charset=UTF-8");
    resp.getWriter().print(json);
  }

  public void getById(long id, HttpServletResponse resp) throws IOException {
    try {
      Post post = service.getById(id);
      String json = gson.toJson(post);
      resp.setContentType("application/json;charset=UTF-8");
      resp.getWriter().print(json);
    } catch (NotFoundException e) {
      resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
    }
  }

  public void save(Reader reader, HttpServletResponse resp) throws IOException {
    Post post = gson.fromJson(reader, Post.class);
    Post saved = service.save(post);
    String json = gson.toJson(saved);
    resp.setContentType("application/json;charset=UTF-8");
    resp.getWriter().print(json);
  }

  public void removeById(long id, HttpServletResponse resp) throws IOException {
    service.removeById(id);
    resp.setStatus(HttpServletResponse.SC_OK);
  }
}