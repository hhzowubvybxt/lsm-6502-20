import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login as apiLogin, logout as apiLogout, getCurrentUser } from '@/api/auth'

export const useAuthStore = defineStore('auth', () => {
  const user = ref(null)
  const isAuthenticated = ref(false)

  const login = async (username, password) => {
    try {
      const response = await apiLogin(username, password)
      if (response.code === 200) {
        user.value = response.data
        isAuthenticated.value = true
        return true
      }
      return false
    } catch (error) {
      throw error
    }
  }

  const logout = async () => {
    try {
      await apiLogout()
    } catch (error) {
      console.error('Logout error:', error)
    } finally {
      user.value = null
      isAuthenticated.value = false
    }
  }

  const checkAuth = async () => {
    try {
      const response = await getCurrentUser()
      if (response.code === 200) {
        user.value = response.data
        isAuthenticated.value = true
        return true
      }
      return false
    } catch (error) {
      user.value = null
      isAuthenticated.value = false
      return false
    }
  }

  return {
    user,
    isAuthenticated,
    login,
    logout,
    checkAuth
  }
})
