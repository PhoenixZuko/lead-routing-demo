<template>
  <div>
    <AppHeader />

    <main class="max-w-6xl mx-auto px-6 pt-28 pb-10 min-h-[70vh]">
      <router-view />
    </main>

    <FooterComponent />
  </div>
</template>

<script setup>
import AppHeader from './components/AppHeader.vue'
import FooterComponent from './components/Footer.vue'
</script>
