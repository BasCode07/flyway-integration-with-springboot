package com.bascode_dev.bookmarks_service.Imp;

import com.bascode_dev.handle_exception.BookmarksNotFound;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bascode_dev.bookmarks.Bookmark;
import com.bascode_dev.bookmarks_repository.BookmarksRepository;
import com.bascode_dev.bookmarks_service.BookmarksService;

@Service
public class BookmarksServiceImp implements BookmarksService{
	
	@Autowired
	private BookmarksRepository repository;
	
	@Override
	public Bookmark saveBookmark(Bookmark bookmark) {
		System.out.println(bookmark.toString()+ "This is service class");
		return repository.save(bookmark);
	}

	@Override
	public void updateBookmarks(Long id, Bookmark bookmark) {
		Bookmark exitingBook = repository.findById(id).
				orElseThrow( () -> new BookmarksNotFound("bookmark with the given id not found"));
		exitingBook.setTitle(bookmark.getTitle());
		exitingBook.setUrl(bookmark.getUrl());
		repository.save(exitingBook);
	}

	@Override
	public List<Bookmark> getAllBook() {
		return repository.findAll();
	}
	
	

}
