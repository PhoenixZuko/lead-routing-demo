<script setup lang="ts">
import { ref, onMounted, computed } from "vue"
import { getQuestions, submitAnswers } from "../services/api"

const questions = ref<any[]>([])
const answers = ref<Record<string, any>>({})
const currentIndex = ref(0)
const result = ref<any>(null)

// Progres vizual
const progress = computed(() =>
  ((currentIndex.value + 1) / questions.value.length) * 100
)

// Validează răspunsul curent
const isValid = computed(() => {
  const q = questions.value[currentIndex.value]
  const value = answers.value[q?.id]

  if (!value || value === "") return false

  if (q?.validation?.pattern) {
    const regex = new RegExp(q.validation.pattern)
    return regex.test(String(value).trim().toUpperCase())
  }

  return true
})

onMounted(async () => {
  const data = await getQuestions()
  questions.value = data.questions

  for (const q of questions.value) answers.value[q.id] = ""
})

async function nextStep() {
  if (currentIndex.value < questions.value.length - 1) {
    currentIndex.value++
  } else {
    const payload = { ...answers.value }
    result.value = await submitAnswers(payload)
  }
}

function goBack() {
  if (currentIndex.value > 0) currentIndex.value--
}
</script>

<template>
  <section class="mt-28 max-w-4xl mx-auto px-6">

    <h2 class="text-4xl font-bold text-ej-green mb-10 text-center">
      Keuzehulp — Heating Recommendation Wizard
    </h2>

    <!-- Progres -->
    <div class="mb-10">
      <div class="flex justify-between text-sm text-gray-600 mb-1">
        <span>Question {{ currentIndex + 1 }}/{{ questions.length }}</span>
        <span>{{ Math.round(progress) }}%</span>
      </div>

      <div class="w-full bg-gray-200 rounded-full h-3 overflow-hidden">
        <div
          class="bg-ej-green h-3 transition-all duration-500"
          :style="{ width: progress + '%' }"
        ></div>
      </div>
    </div>

    <!-- Întrebări -->
    <div v-if="questions.length > 0" class="flex gap-6">

      <div class="flex-1 bg-white p-8 rounded-2xl shadow-lg border border-gray-100">
        <h3 class="text-2xl font-semibold text-gray-800 mb-6">
          {{ questions[currentIndex].label }}
        </h3>

        <!-- Select -->
        <select
          v-if="questions[currentIndex].type === 'select'"
          class="border p-3 rounded w-full bg-white text-black"
          v-model="answers[questions[currentIndex].id]"
        >
          <option disabled value="">Select an option...</option>
          <option
            v-for="opt in questions[currentIndex].options"
            :key="opt.value"
            :value="opt.value"
          >
            {{ opt.value }}
          </option>
        </select>

        <!-- Number -->
        <input
          v-if="questions[currentIndex].type === 'number'"
          type="number"
          placeholder="Enter value..."
          v-model="answers[questions[currentIndex].id]"
          class="border border-gray-300 p-3 rounded-lg w-full
                 focus:ring-2 focus:ring-ej-green focus:outline-none"
        />

        <!-- Text (postal code etc.) -->
        <input
          v-if="questions[currentIndex].type === 'text'"
          type="text"
          placeholder="Enter postal code (e.g. 3011 AB)"
          v-model="answers[questions[currentIndex].id]"
          class="border border-gray-300 p-3 rounded-lg w-full uppercase
                 focus:ring-2 focus:ring-ej-green focus:outline-none"
        />

        <!-- Butoane -->
        <div class="flex justify-between mt-10">
          <button
            @click="goBack"
            :disabled="currentIndex === 0"
            class="px-6 py-3 rounded-xl bg-gray-200 text-gray-700 disabled:opacity-40"
          >
            Back
          </button>

          <button
            @click="nextStep"
            :disabled="!isValid"
            class="px-8 py-3 rounded-xl shadow text-white font-semibold transition
              disabled:opacity-40
              bg-ej-greenLight hover:bg-ej-green"
          >
            {{ currentIndex === questions.length - 1 ? "Submit" : "Next" }}
          </button>
        </div>
      </div>

      <!-- Rezumat -->
      <aside class="w-60 bg-white shadow-lg rounded-xl p-5 border border-gray-100 hidden lg:block">
        <h4 class="font-semibold mb-3 text-gray-800">Your Answers</h4>
        <ul class="text-sm space-y-1">
          <li
            v-for="q in questions"
            :key="q.id"
            class="flex flex-col"
          >
            <span class="font-medium text-gray-700">{{ q.label }}</span>
            <span class="text-gray-600 truncate">
              {{ answers[q.id] || "-" }}
            </span>
          </li>
        </ul>
      </aside>
    </div>

    <!-- Rezultat -->
    <div
      v-if="result"
      class="mt-12 p-10 bg-ej-green text-white rounded-2xl shadow-lg text-center"
    >
      <p class="text-3xl font-bold mb-4">
        Recommendation: {{ result.recommendation }}
      </p>
      <p class="text-xl">
        Score:
        <span class="font-bold">{{ result.score }}</span>
      </p>
    </div>
<a
  v-if="result && result.partnerUrl"
  :href="result.partnerUrl"
  target="_blank"
  rel="noopener noreferrer"
  class="px-8 py-3 bg-white text-ej-green rounded-xl shadow hover:bg-gray-100"
>
  Continue to {{ result.partnerName }}
</a>

  </section>
</template>
