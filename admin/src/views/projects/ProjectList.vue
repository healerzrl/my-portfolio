<template>
  <div class="projects-container">
    <div class="header-actions">
      <button class="apple-primary-btn">+ New Project</button>
    </div>
    
    <div class="project-grid">
      <div v-for="project in projects" :key="project.id" class="project-card">
        <div class="image-wrapper">
          <img :src="project.coverImage || 'https://placehold.co/600x400'" :alt="project.title" class="cover-image" />
        </div>
        <div class="card-content">
          <h3 class="project-title">{{ project.title }}</h3>
          <p class="project-desc">{{ project.description }}</p>
        </div>
      </div>
      
      <!-- Empty State -->
      <div v-if="projects.length === 0" class="empty-state">
        <p>No projects yet. Start by adding one.</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import axios from 'axios';

interface Project {
  id: number;
  title: string;
  description: string;
  coverImage: string;
  videoUrl: string;
}

const projects = ref<Project[]>([]);

onMounted(async () => {
  try {
    const res = await axios.get('/api/projects');
    if (res.data.code === 200) {
      projects.value = res.data.data;
    }
  } catch (error) {
    console.error('Failed to fetch projects:', error);
  }
});
</script>

<style scoped>
.projects-container {
  max-width: 1200px;
  margin: 0 auto;
}

.header-actions {
  display: flex;
  justify-content: flex-end;
  margin-bottom: 30px;
}

.apple-primary-btn {
  background-color: #0071e3;
  color: #fff;
  border: none;
  padding: 8px 16px;
  border-radius: 18px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.2s;
}

.apple-primary-btn:hover {
  background-color: #0077ed;
}

.project-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 30px;
}

.project-card {
  background: #fff;
  border-radius: 18px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s cubic-bezier(0.34, 1.56, 0.64, 1), box-shadow 0.3s ease;
  cursor: pointer;
}

.project-card:hover {
  transform: scale(1.02);
  box-shadow: 0 12px 24px rgba(0, 0, 0, 0.1);
}

.image-wrapper {
  height: 200px;
  overflow: hidden;
  background-color: #f0f0f0;
}

.cover-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s ease;
}

.project-card:hover .cover-image {
  transform: scale(1.05);
}

.card-content {
  padding: 20px;
}

.project-title {
  font-size: 18px;
  font-weight: 600;
  margin: 0 0 8px 0;
  color: #1d1d1f;
}

.project-desc {
  font-size: 14px;
  color: #86868b;
  line-height: 1.4;
  margin: 0;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.empty-state {
  grid-column: 1 / -1;
  text-align: center;
  padding: 60px;
  color: #86868b;
}
</style>
