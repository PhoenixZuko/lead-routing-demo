/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{vue,js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        ej: {
          green: "#00944E",
          greenLight: "#00B16A",
          dark: "#333333",
          yellow: "#FFC600",
        }
      }
    },
  },
  plugins: [],
}
