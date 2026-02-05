<template>
  <div class="login-container">
    <div class="login-card">
      <div class="logo-area">
        <img src="/vite.svg" alt="Logo" class="logo" />
      </div>
      <h1 class="title">Sign in to Portfolio</h1>
      <p class="subtitle">Enter your credentials to access the admin panel.</p>
      
      <form @submit.prevent="handleLogin" class="login-form">
        <div class="input-group">
          <input 
            type="text" 
            v-model="username" 
            placeholder="Username" 
            required 
            class="apple-input"
          />
        </div>
        <div class="input-group">
          <input 
            type="password" 
            v-model="password" 
            placeholder="Password" 
            required 
            class="apple-input"
          />
        </div>
        
        <button type="submit" class="apple-button" :disabled="loading">
          <span v-if="loading">Signing in...</span>
          <span v-else>Sign In</span>
        </button>
      </form>
      
      <div class="footer-links">
        <a href="#">Forgot password?</a>
        <span class="divider">•</span>
        <a href="#">Create Apple ID</a>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import axios from 'axios';

const username = ref('');
const password = ref('');
const loading = ref(false);
const router = useRouter();

const handleLogin = async () => {
  loading.value = true;
  try {
    const res = await axios.post('/api/users/login', { 
      username: username.value, 
      password: password.value 
    });
    
    if (res.data.code === 200) {
      console.log('Login successful:', res.data.data);
      // In real app, store token here
      router.push('/dashboard');
    } else {
      alert(res.data.msg || 'Login Failed');
    }
  } catch (error) {
    console.error(error);
    alert('Network Error or Server Error');
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
/* Apple Style CSS */
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background-color: #f5f5f7; /* Apple light gray background */
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
}

.login-card {
  width: 100%;
  max-width: 400px;
  padding: 40px;
  text-align: center;
}

.logo {
  width: 50px;
  height: 50px;
  margin-bottom: 20px;
}

.title {
  font-size: 28px;
  font-weight: 600;
  color: #1d1d1f;
  margin-bottom: 10px;
}

.subtitle {
  font-size: 17px;
  color: #86868b;
  margin-bottom: 40px;
}

.login-form {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.input-group {
  position: relative;
}

.apple-input {
  width: 100%;
  padding: 18px 16px;
  font-size: 17px;
  border: 1px solid #d2d2d7;
  border-radius: 12px;
  background-color: #fff;
  color: #1d1d1f;
  transition: all 0.2s ease;
  box-sizing: border-box;
}

.apple-input:focus {
  outline: none;
  border-color: #0071e3;
  box-shadow: 0 0 0 4px rgba(0, 113, 227, 0.1);
}

.apple-input::placeholder {
  color: #86868b;
}

.apple-button {
  width: 100%;
  padding: 18px;
  font-size: 17px;
  font-weight: 600;
  color: #fff;
  background-color: #0071e3;
  border: none;
  border-radius: 12px;
  cursor: pointer;
  transition: background-color 0.2s ease;
  margin-top: 20px;
}

.apple-button:hover {
  background-color: #0077ed;
}

.apple-button:disabled {
  background-color: #86868b;
  cursor: not-allowed;
}

.footer-links {
  margin-top: 30px;
  font-size: 14px;
  color: #0071e3;
}

.footer-links a {
  color: #0071e3;
  text-decoration: none;
}

.footer-links a:hover {
  text-decoration: underline;
}

.divider {
  margin: 0 10px;
  color: #86868b;
}
</style>
