package com.portfolio.server.mapper;

import com.portfolio.server.entity.Project;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ProjectMapper {
    
    @Select("SELECT * FROM projects ORDER BY created_at DESC")
    @Results({
        @Result(property = "coverImage", column = "cover_image"),
        @Result(property = "videoUrl", column = "video_url"),
        @Result(property = "demoUrl", column = "demo_url"),
        @Result(property = "githubUrl", column = "github_url"),
        @Result(property = "createdAt", column = "created_at")
    })
    List<Project> findAll();

    @Select("SELECT * FROM projects WHERE id = #{id}")
    @Results({
        @Result(property = "coverImage", column = "cover_image"),
        @Result(property = "videoUrl", column = "video_url"),
        @Result(property = "demoUrl", column = "demo_url"),
        @Result(property = "githubUrl", column = "github_url"),
        @Result(property = "createdAt", column = "created_at")
    })
    Project findById(Integer id);

    @Insert("INSERT INTO projects(title, description, cover_image, video_url, demo_url, github_url, tags) " +
            "VALUES(#{title}, #{description}, #{coverImage}, #{videoUrl}, #{demoUrl}, #{githubUrl}, #{tags})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Project project);

    @Update("UPDATE projects SET title=#{title}, description=#{description}, cover_image=#{coverImage}, " +
            "video_url=#{videoUrl}, demo_url=#{demoUrl}, github_url=#{githubUrl}, tags=#{tags} WHERE id=#{id}")
    void update(Project project);

    @Delete("DELETE FROM projects WHERE id = #{id}")
    void deleteById(Integer id);
}
