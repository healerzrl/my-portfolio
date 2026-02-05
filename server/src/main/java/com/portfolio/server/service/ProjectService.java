package com.portfolio.server.service;

import com.portfolio.server.common.Result;
import com.portfolio.server.entity.Project;
import com.portfolio.server.mapper.ProjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectMapper projectMapper;

    public Result<List<Project>> getProjects() {
        return Result.success(projectMapper.findAll());
    }

    public Result<String> addProject(Project project) {
        projectMapper.insert(project);
        return Result.success("Project added successfully");
    }

    public Result<String> updateProject(Project project) {
        projectMapper.update(project);
        return Result.success("Project updated successfully");
    }

    public Result<String> deleteProject(Integer id) {
        projectMapper.deleteById(id);
        return Result.success("Project deleted successfully");
    }
}
