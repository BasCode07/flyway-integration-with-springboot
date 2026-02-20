package com.bascode_dev.bookmarks_repository;

import com.bascode_dev.bookmarks.Bookmark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookmarksRepository extends JpaRepository<Bookmark, Long> {
}
