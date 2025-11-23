<template>
  <header class="fixed top-0 left-0 w-full bg-ej-green text-white shadow z-50">
    <nav class="max-w-6xl mx-auto flex items-center justify-between px-6 py-4">
      <h1 class="text-2xl font-bold tracking-wide">
        EnergieJungle Demo
      </h1>

      <ul class="flex items-center gap-8 text-lg">
        <li>
          <router-link to="/" class="hover:text-ej-yellow transition">
            Home
          </router-link>
        </li>
        <li>
          <router-link to="/lead" class="hover:text-ej-yellow transition">
            Lead Flow
          </router-link>
        </li>
        <li>
          <router-link to="/keuzehulp" class="hover:text-ej-yellow transition">
            Keuzehulp
          </router-link>
        </li>
      </ul>
    </nav>
  </header>
</template>
