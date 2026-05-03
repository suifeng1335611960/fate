import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    allowedHosts: ['sloshed-unreveling-rosette.ngrok-free.dev', 'gaoxiaof.nat100.top'],
    proxy: {
      '/api': {
        target: 'http://192.168.43.24:8080',
        changeOrigin: true
      },
      '/uploads': {
        target: 'http://192.168.43.24:8080',
        changeOrigin: true
      },
      '/ws': {
        target: 'http://192.168.43.24:8080',
        changeOrigin: true,
        ws: true
      }
    }
  }
})
