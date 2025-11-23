<template>
  <section class="mt-10">
    <!-- Hero Title -->
    <h1 class="text-5xl font-extrabold text-ej-green leading-tight mb-4">
      EnergieJungle Lead Routing Demo
    </h1>

    <!-- Intro Paragraph -->
    <p class="text-lg text-gray-700 max-w-3xl leading-relaxed mb-8">
      This demo environment is designed to simulate the logic behind EnergieJungle’s
      lead routing and decision-making flow. The goal is to help homeowners better
      understand which heat pump solutions fit their home, and how leads are distributed
      to partners based on capacity, preferences, and availability.
    </p>

    <!-- Feature Section -->
    <div class="bg-gray-50 border border-gray-200 p-6 rounded-xl shadow-sm max-w-3xl mb-10">
      <h2 class="text-2xl font-bold text-ej-green mb-4">What this demo includes</h2>

      <ul class="list-disc list-inside text-gray-700 leading-relaxed space-y-2">
        <li>Interactive pages built with Vue 3 & TailwindCSS</li>
        <li>Backend communication with a Kotlin/Spring Boot API</li>
        <li>Placeholder logic for lead routing simulations</li>
        <li>Infrastructure ready for future flow steps, validation, and scoring</li>
      </ul>
    </div>

    <!-- Button to Lead Page -->
    <router-link
      to="/lead"
      class="inline-block bg-ej-greenLight text-white px-8 py-3 rounded-lg text-lg font-semibold shadow hover:bg-ej-green transition"
    >
      Open Lead Flow Simulation
    </router-link>
  </section>
</template>

<script setup>
// no logic needed for now
</script>
