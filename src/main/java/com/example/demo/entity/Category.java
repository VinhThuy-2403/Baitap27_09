package com.example.demo.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;


@Entity @Table(name = "categories")

public class Category {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;

	  @Column(nullable=false, length=120)
	  private String name;

	  public Long getId() {
		return id;
	}

	  public void setId(Long id) {
		  this.id = id;
	  }

	  public String getName() {
		  return name;
	  }

	  public void setName(String name) {
		  this.name = name;
	  }

	  public String getImages() {
		  return images;
	  }

	  public void setImages(String images) {
		  this.images = images;
	  }

	  public Set<User> getUsers() {
		  return users;
	  }

	  public void setUsers(Set<User> users) {
		  this.users = users;
	  }

	  @Column(length=500)
	  private String images;

	  // mappedBy để phản chiếu Many-to-Many với User
	  @ManyToMany(mappedBy = "categories")
	  private Set<User> users = new HashSet<>();
}
