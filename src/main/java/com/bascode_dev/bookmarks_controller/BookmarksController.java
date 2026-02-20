package com.bascode_dev.bookmarks_controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bascode_dev.bookmarks.Bookmark;
import com.bascode_dev.bookmarks_service.BookmarksService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class BookmarksController {
	
	@Autowired
	private BookmarksService service;
	
	
	@PostMapping("/add")
	public ResponseEntity<Bookmark> addBookmark( @RequestBody @Valid Bookmark bookMark ){
		return new ResponseEntity<>(service.saveBookmark(bookMark), HttpStatus.CREATED);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateBookmark(@PathVariable Long id, @RequestBody Bookmark bookmark){
		service.updateBookmarks(id, bookmark);
		return ResponseEntity.ok("bookmarks updated successfully");
	}
	
	@GetMapping("/books")
	public ResponseEntity<List<Bookmark>> getAll(){
		return new ResponseEntity<>(service.getAllBook(), HttpStatus.OK);
	}

}
