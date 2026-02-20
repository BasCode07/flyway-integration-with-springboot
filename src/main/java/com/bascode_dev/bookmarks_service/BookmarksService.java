package com.bascode_dev.bookmarks_service;

import java.util.List;

import com.bascode_dev.bookmarks.Bookmark;




public interface BookmarksService {
	
	Bookmark saveBookmark(Bookmark bookmark);
	void updateBookmarks(Long id, Bookmark bookmark);
	List<Bookmark> getAllBook();

}
