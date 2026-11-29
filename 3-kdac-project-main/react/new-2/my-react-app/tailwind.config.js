/** @type {import('tailwindcss').Config} */
module.exports = {
    content: [
      "./index.html",
      "./src/**/*.{js,ts,jsx,tsx}",
    ],
    theme: {
      extend: {
        // Custom color palette
        colors: {
          primary: {
            50: '#f0f9ff',
            100: '#e0f2fe',
            200: '#bae6fd',
            300: '#7dd3fc',
            400: '#38bdf8',
            500: '#0ea5e9', // Main primary color
            600: '#0284c7',
            700: '#0369a1',
            800: '#075985',
            900: '#0c4a6e',
          },
          secondary: {
            50: '#fefce8',
            100: '#fef9c3',
            200: '#fef08a',
            300: '#fde047',
            400: '#facc15', // Main secondary color
            500: '#eab308',
            600: '#ca8a04',
            700: '#a16207',
            800: '#854d0e',
            900: '#713f12',
          },
          accent: '#ff6b6b', // Single accent color for highlights
          neutral: {
            50: '#f9fafb',
            100: '#f3f4f6',
            200: '#e5e7eb',
            300: '#d1d5db',
            400: '#9ca3af',
            500: '#6b7280',
            600: '#4b5563',
            700: '#374151',
            800: '#1f2a44',
            900: '#111827',
          },
        },
        // Custom fonts
        fontFamily: {
          heading: ['Inter', 'sans-serif'],
          body: ['Roboto', 'sans-serif'],
        },
        // Custom spacing for consistent padding/margins
        spacing: {
          '18': '4.5rem', // e.g., p-18, m-18
          '22': '5.5rem',
        },
        // Custom box shadows
        boxShadow: {
          'soft': '0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -2px rgba(0, 0, 0, 0.05)',
          'deep': '0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05)',
        },
        // Custom breakpoints
        screens: {
          'xs': '475px', // Extra-small devices
          '2xl': '1440px', // Larger desktops
        },
      },
    },
    plugins: [
      // Add plugins if needed (e.g., for forms or typography)
      require('@tailwindcss/forms'), // Optional: for better form styling
    ],
  };