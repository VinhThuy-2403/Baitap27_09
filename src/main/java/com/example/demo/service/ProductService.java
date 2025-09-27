package com.example.demo.service;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductService {
	private final ProductRepository repo;
	private final UserRepository userRepo;
	private final CategoryRepository categoryRepo;
	
	

	public ProductService(ProductRepository repo, UserRepository userRepo, CategoryRepository categoryRepo) {
		super();
		this.repo = repo;
		this.userRepo = userRepo;
		this.categoryRepo = categoryRepo;
	}

	public List<Product> findAll() {
		return repo.findAll();
	}

	public List<Product> findAllOrderByPriceAsc() {
		return repo.findAllByOrderByPriceAsc();
	}

	public List<Product> findByCategory(Long categoryId) {
		return repo.findByCategory_Id(categoryId);
	}

	public Product findById(Long id) {
		return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Product not found"));
	}

	public Product create(Product p, Long userId, Long categoryId) {
		User u = userRepo.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found"));
		Category c = categoryRepo.findById(categoryId)
				.orElseThrow(() -> new NoSuchElementException("Category not found"));
		p.setUser(u);
		p.setCategory(c);
		return repo.save(p);
	}

	public Product update(Long id, Product payload, Long userId, Long categoryId) {
		Product p = findById(id);
		p.setTitle(payload.getTitle());
		p.setQuantity(payload.getQuantity());
		p.setDesc(payload.getDesc());
		p.setPrice(payload.getPrice());
		if (userId != null)
			p.setUser(userRepo.findById(userId).orElseThrow());
		if (categoryId != null)
			p.setCategory(categoryRepo.findById(categoryId).orElseThrow());
		return repo.save(p);
	}

	public boolean delete(Long id) {
		if (!repo.existsById(id))
			return false;
		repo.deleteById(id);
		return true;
	}
}
