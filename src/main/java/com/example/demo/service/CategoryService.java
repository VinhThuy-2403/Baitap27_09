package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;

import java.util.*;

@Service
public class CategoryService {
	public CategoryService(CategoryRepository repo) {
		super();
		this.repo = repo;
	}

	private final CategoryRepository repo;

	public List<Category> findAll() {
		return repo.findAll();
	}

	public Category findById(Long id) {
		return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Category not found"));
	}

	public Category create(Category c) {
		return repo.save(c);
	}

	public Category update(Long id, Category payload) {
		Category c = findById(id);
		c.setName(payload.getName());
		c.setImages(payload.getImages());
		return repo.save(c);
	}

	public boolean delete(Long id) {
		if (!repo.existsById(id))
			return false;
		repo.deleteById(id);
		return true;
	}
}
