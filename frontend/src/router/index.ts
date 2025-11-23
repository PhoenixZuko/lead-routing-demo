import { createRouter, createWebHistory } from 'vue-router'
import Home from '../pages/Home.vue'
import LeadFlow from '../pages/LeadFlow.vue'
import Keuzehulp from '../pages/Keuzehulp.vue'

const routes = [
  { path: '/', component: Home },
  { path: '/lead', component: LeadFlow },
  { path: '/keuzehulp', component: Keuzehulp },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

export default router
