import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import PublishView from '../views/PublishView.vue'
import MineView from '../views/MineView.vue'
import MinePublishView from '../views/MinePublishView.vue'
import MineMessagesView from '../views/MineMessagesView.vue'
import MineFavoritesView from '../views/MineFavoritesView.vue'
import MineFavoritedView from '../views/MineFavoritedView.vue'
import ProfileDetailView from '../views/ProfileDetailView.vue'
import ChatView from '../views/ChatView.vue'

export const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name: 'home', component: HomeView },
    { path: '/publish', name: 'publish', component: PublishView },
    { path: '/mine', name: 'mine', component: MineView },
    { path: '/mine/publish', name: 'mine-publish', component: MinePublishView },
    { path: '/mine/favorites', name: 'mine-favorites', component: MineFavoritesView },
    { path: '/mine/favorited', name: 'mine-favorited', component: MineFavoritedView },
    { path: '/mine/messages', name: 'mine-messages', component: MineMessagesView },
    { path: '/profiles/:id', name: 'profile-detail', component: ProfileDetailView },
    { path: '/chat/:userId', name: 'chat', component: ChatView }
  ]
})
