import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    // 프록시 설정(백엔드 서버에서 CORS 설정 필요 없음)
    proxy: {
      '/api' : {
        // 실제 요청을 보낼 백엔드 주소
        target: 'http://localhost:8080',
        // 요청 헤더 Host 를 target 으로 변경
        // Host: http://localhost:5173/api/boards
        // ➡ Host: http://localhost:8080/boards
        changeOrigin: true,
        // https 지원 여부
        // secure: false,
        //rewrite: (path) => path.replace(/^\/api/, '')
      }
    }
  }   
})
