import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import PublishView from '../views/PublishView.vue'
import MineView from '../views/MineView.vue'
import ProfileDetailView from '../views/ProfileDetailView.vue'
import ChatView from '../views/ChatView.vue'

export const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name: 'home', component: HomeView },
    { path: '/publish', name: 'publish', component: PublishView },
    { path: '/mine', name: 'mine', component: MineView },
    { path: '/profiles/:id', name: 'profile-detail', component: ProfileDetailView },
    { path: '/chat/:userId', name: 'chat', component: ChatView }
  ]
})
