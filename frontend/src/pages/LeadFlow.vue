<script setup lang="ts">
import { ref, onMounted } from "vue"

const history = ref<any[]>([])

onMounted(async () => {
  const res = await fetch("http://localhost:9090/api/keuzehulp/history")
  const data = await res.json()
  history.value = data.history
})
</script>

<template>
  <section class="mt-32 max-w-4xl mx-auto px-6">
    <h2 class="text-4xl font-bold text-ej-green mb-6 text-center">
      Lead Flow — Submission History
    </h2>

    <div v-if="history.length > 0">
      <div
        v-for="item in history"
        :key="item.id"
        class="p-4 mb-4 bg-white rounded-xl shadow border"
      >
        <p class="font-bold text-lg">Lead #{{ item.id }}</p>
        <p class="text-gray-600 text-sm">{{ item.timestamp }}</p>

        <div class="mt-3">
          <p class="font-semibold">Recommendation: {{ item.recommendation }}</p>
          <p>Score: <strong>{{ item.score }}</strong></p>
        
          <div v-if="item.partnerName" class="mt-1">
            <p class="text-gray-700">
              Partner: <strong>{{ item.partnerName }}</strong>
            </p>
        
            <a
              v-if="item.partnerUrl"
              :href="item.partnerUrl"
              target="_blank"
              rel="noopener noreferrer"
              class="text-blue-600 underline"
            >
              View partner
            </a>
          </div>
        </div>
        

        <details class="mt-3">
          <summary class="cursor-pointer text-ej-green">View Answers</summary>
          <pre class="bg-gray-100 p-3 mt-2 rounded">{{ item.answers }}</pre>
        </details>
      </div>
    </div>

    <p v-else class="text-center text-gray-500 mt-10">
      No leads submitted yet.
    </p>
  </section>
</template>
