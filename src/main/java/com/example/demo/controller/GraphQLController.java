package com.example.demo.controller;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;

import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Set;

@Controller
public class GraphQLController {

  private final UserService userService;
  private final CategoryService categoryService;
  private final ProductService productService;

  // Constructor injection (không dùng Lombok)
  public GraphQLController(UserService userService, CategoryService categoryService, ProductService productService) {
    this.userService = userService;
    this.categoryService = categoryService;
    this.productService = productService;
  }

  /* ================== QUERY ================== */
  @QueryMapping
  public List<Product> products() { return productService.findAll(); }

  @QueryMapping
  public List<Product> productsSortedByPriceAsc() { return productService.findAllOrderByPriceAsc(); }

  @QueryMapping
  public List<Product> productsByCategory(@Argument Long categoryId) { return productService.findByCategory(categoryId); }

  @QueryMapping
  public List<User> users() { return userService.findAll(); }

  @QueryMapping
  public List<Category> categories() { return categoryService.findAll(); }

  /* ================ MUTATION: USER ================ */
  @MutationMapping
  public User createUser(@Argument UserInput input, @Argument Set<Long> categoryIds) {
    User u = toUser(input);
    return userService.create(u, categoryIds);
  }

  @MutationMapping
  public User updateUser(@Argument Long id, @Argument UserInput input, @Argument Set<Long> categoryIds) {
    return userService.update(id, toUser(input), categoryIds);
  }

  @MutationMapping
  public Boolean deleteUser(@Argument Long id) { return userService.delete(id); }

  /* ================ MUTATION: CATEGORY ================ */
  @MutationMapping
  public Category createCategory(@Argument CategoryInput input) {
    Category c = new Category();
    c.setName(input.getName());
    c.setImages(input.getImages());
    return categoryService.create(c);
  }

  @MutationMapping
  public Category updateCategory(@Argument Long id, @Argument CategoryInput input) {
    Category payload = new Category();
    payload.setName(input.getName());
    payload.setImages(input.getImages());
    return categoryService.update(id, payload);
  }

  @MutationMapping
  public Boolean deleteCategory(@Argument Long id) { return categoryService.delete(id); }

  /* ================ MUTATION: PRODUCT ================ */
  @MutationMapping
  public Product createProduct(@Argument ProductInput input, @Argument Long userId, @Argument Long categoryId) {
    Product p = toProduct(input);
    return productService.create(p, userId, categoryId);
  }

  @MutationMapping
  public Product updateProduct(@Argument Long id, @Argument ProductInput input, @Argument Long userId, @Argument Long categoryId) {
    return productService.update(id, toProduct(input), userId, categoryId);
  }

  @MutationMapping
  public Boolean deleteProduct(@Argument Long id) { return productService.delete(id); }

  /* ================== FIELD MAPPING (nếu cần) ==================
     Với Spring for GraphQL + JPA, các quan hệ được fetch lazy/auto.
     Nếu bạn muốn kiểm soát riêng, thêm @SchemaMapping tại đây. */

  private User toUser(UserInput in){
    User u = new User();
    u.setFullname(in.getFullname());
    u.setEmail(in.getEmail());
    u.setPassword(in.getPassword());
    u.setPhone(in.getPhone());
    return u;
  }

  private Product toProduct(ProductInput in){
    Product p = new Product();
    p.setTitle(in.getTitle());
    p.setQuantity(in.getQuantity());
    p.setDesc(in.getDesc());
    p.setPrice(in.getPrice());
    return p;
  }

  /* ====== Input DTOs (không dùng Lombok) ====== */
  static class UserInput {
    private String fullname;
    private String email;
    private String password;
    private String phone;

    public UserInput() {}
    public UserInput(String fullname, String email, String password, String phone) {
      this.fullname = fullname;
      this.email = email;
      this.password = password;
      this.phone = phone;
    }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
  }

  static class CategoryInput {
    private String name;
    private String images;

    public CategoryInput() {}
    public CategoryInput(String name, String images) {
      this.name = name;
      this.images = images;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImages() { return images; }
    public void setImages(String images) { this.images = images; }
  }

  static class ProductInput {
    private String title;
    private Integer quantity;
    private String desc;
    private Double price;

    public ProductInput() {}
    public ProductInput(String title, Integer quantity, String desc, Double price) {
      this.title = title;
      this.quantity = quantity;
      this.desc = desc;
      this.price = price;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public String getDesc() { return desc; }
    public void setDesc(String desc) { this.desc = desc; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
  }
}
