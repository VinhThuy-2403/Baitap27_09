package com.example.demo.service;

import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Category;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
	private final UserRepository userRepo;
	private final CategoryRepository categoryRepo;

	public UserService(UserRepository userRepo, CategoryRepository categoryRepo) {
        this.userRepo = userRepo;
        this.categoryRepo = categoryRepo;
    }
	
	public List<User> findAll() {
		return userRepo.findAll();
	}

	public Optional<User> findById(Long id) {
		return userRepo.findById(id);
	}

	public User create(User u, Set<Long> categoryIds) {
		if (categoryIds != null) {
			Set<Category> cats = new HashSet<>(categoryRepo.findAllById(categoryIds));
			u.setCategories(cats);
		}
		return userRepo.save(u);
	}

	public User update(Long id, User payload, Set<Long> categoryIds) {
		return userRepo.findById(id).map(u -> {
			u.setFullname(payload.getFullname());
			u.setEmail(payload.getEmail());
			u.setPassword(payload.getPassword());
			u.setPhone(payload.getPhone());
			if (categoryIds != null) {
				Set<Category> cats = new HashSet<>(categoryRepo.findAllById(categoryIds));
				u.setCategories(cats);
			}
			return userRepo.save(u);
		}).orElseThrow(() -> new NoSuchElementException("User not found"));
	}

	public boolean delete(Long id) {
		if (!userRepo.existsById(id))
			return false;
		userRepo.deleteById(id);
		return true;
	}
}
