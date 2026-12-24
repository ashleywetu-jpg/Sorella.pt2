import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

// Serves the original uploaded product photographs directly from ../public
// with zero copying or renaming.
export default defineConfig({
  plugins: [react()],
  publicDir: '../public',
  server: {
    port: 5173,
    open: true,
  },
});
