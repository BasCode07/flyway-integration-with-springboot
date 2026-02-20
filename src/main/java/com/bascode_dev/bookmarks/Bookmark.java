package com.bascode_dev.bookmarks;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.ColumnDefault;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Entity
@Table(name = "bookmarks")
@EntityListeners(AuditingEntityListener.class)
public class Bookmark {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bookmarks_id_gen")
    @SequenceGenerator(name = "bookmarks_id_gen", sequenceName = "bookmark_id_seq")
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 200)
    @NotBlank(message = "bookmarks title is required")
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Size(max = 500)
    @NotBlank(message = "bookmarks url is required")
    @Column(name = "url", nullable = false, length = 500)
    private String url;


    @ColumnDefault("now()")
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant created_at;

    @Column(name = "updated_at", insertable = false)
    @LastModifiedDate
    private  Instant updated_at;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @Size(max = 200) @NotBlank(message = "bookmarks title is required") String getTitle() {
        return title;
    }

    public void setTitle(@Size(max = 200) @NotBlank(message = "bookmarks title is required") String title) {
        this.title = title;
    }

    public @Size(max = 500) @NotBlank(message = "bookmarks url is required") String getUrl() {
        return url;
    }

    public void setUrl(@Size(max = 500) @NotBlank(message = "bookmarks url is required") String url) {
        this.url = url;
    }

    public Instant getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Instant created_at) {
        this.created_at = created_at;
    }

    public Instant getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Instant updated_at) {
        this.updated_at = updated_at;
    }

    @Override
    public String toString() {
        return "Bookmark{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", url='" + url + '\'' +
                ", created_at=" + created_at +
                ", updated_at=" + updated_at +
                '}';
    }
}
