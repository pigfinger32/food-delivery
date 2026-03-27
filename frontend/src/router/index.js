import { createRouter, createWebHashHistory } from 'vue-router';

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    {
      path: '/',
      component: () => import('../components/pages/Index.vue'),
    },
    {
      path: '/deliveries',
      component: () => import('../components/ui/DeliveryGrid.vue'),
    },
    {
      path: '/riderAssignments',
      component: () => import('../components/ui/RiderAssignmentGrid.vue'),
    },
    {
      path: '/orders',
      component: () => import('../components/ui/OrderGrid.vue'),
    },
    {
      path: '/orderStatusHistories',
      component: () => import('../components/ui/OrderStatusHistoryGrid.vue'),
    },
    {
      path: '/cookingOrders',
      component: () => import('../components/ui/CookingOrderGrid.vue'),
    },
    {
      path: '/cookingProcesses',
      component: () => import('../components/ui/CookingProcessGrid.vue'),
    },
    {
      path: '/orderViews',
      component: () => import('../components/ui/OrderViewGrid.vue'),
    },
    {
      path: '/paymentViews',
      component: () => import('../components/ui/PaymentViewGrid.vue'),
    },
    {
      path: '/cookingViews',
      component: () => import('../components/ui/CookingViewGrid.vue'),
    },
    {
      path: '/deliveryViews',
      component: () => import('../components/ui/DeliveryViewGrid.vue'),
    },
  ],
})

export default router;
