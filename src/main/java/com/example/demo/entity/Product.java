package com.example.demo.entity;

import jakarta.persistence.*;




@Entity @Table(name = "products")

public class Product {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;

	  @Column(nullable=false, length=200)
	  private String title;

	  private Integer quantity;

	  @Column(name="description", length=2000)
	  private String desc;

	  public Long getId() {
		return id;
	}

	  public void setId(Long id) {
		  this.id = id;
	  }

	  public String getTitle() {
		  return title;
	  }

	  public void setTitle(String title) {
		  this.title = title;
	  }

	  public Integer getQuantity() {
		  return quantity;
	  }

	  public void setQuantity(Integer quantity) {
		  this.quantity = quantity;
	  }

	  public String getDesc() {
		  return desc;
	  }

	  public void setDesc(String desc) {
		  this.desc = desc;
	  }

	  public Double getPrice() {
		  return price;
	  }

	  public void setPrice(Double price) {
		  this.price = price;
	  }

	  public User getUser() {
		  return user;
	  }

	  public void setUser(User user) {
		  this.user = user;
	  }

	  public Category getCategory() {
		  return category;
	  }

	  public void setCategory(Category category) {
		  this.category = category;
	  }

	  @Column(nullable=false)
	  private Double price;

	  // Chủ sở hữu sản phẩm (theo đề: Product có userId)
	  @ManyToOne
	  @JoinColumn(name = "user_id", nullable=false)
	  private User user;

	  // Để "lấy product theo category", ta cho Product thuộc 1 Category (nếu muốn N-N, bạn đổi sang @ManyToMany)
	  @ManyToOne
	  @JoinColumn(name = "category_id", nullable=false)
	  private Category category;
}
