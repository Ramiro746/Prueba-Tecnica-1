import { createRouter, createWebHistory } from 'vue-router'
import listaCoches from '@/views/listaCoches.vue'

const routes = [
  {
    path: '/',
    name:'listaCoches',
    component:listaCoches
  }

]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

export default router
