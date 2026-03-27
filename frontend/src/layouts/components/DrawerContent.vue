<script setup>
import {
  VerticalNavLink,
  VerticalNavSectionTitle,
} from '@layouts'
</script>

<template>
    <ul>
        <VerticalNavSectionTitle :item="{ heading: '배달 관리' }" />
        <VerticalNavLink
            :item="{
                title: '배달',
                to: '/deliveries',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '라이더 배정',
                to: '/riderAssignments',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '배달 상태 조회',
                to: '/deliveryStatuses',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '라이더 배차 목록',
                to: '/riderAssignmentLists',
            }"
        />
        <VerticalNavSectionTitle :item="{ heading: '주문 관리' }" />
        <VerticalNavLink
            :item="{
                title: '주문',
                to: '/orders',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '주문 상태 이력',
                to: '/orderStatusHistories',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '주문 요약',
                to: '/orderSummaries',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '상태 이력 로그 조회',
                to: '/statusHistoryLogs',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '주문 상세',
                to: '/orderDetails',
            }"
        />
        <VerticalNavSectionTitle :item="{ heading: '상점/요리 관리' }" />
        <VerticalNavLink
            :item="{
                title: '요리 주문',
                to: '/cookingOrders',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '조리 프로세스',
                to: '/cookingProcesses',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '요리 프로세스 대시보드',
                to: '/cookingProcessDashboards',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '요리 주문 목록',
                to: '/cookingOrderLists',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '요리 주문 상세',
                to: '/cookingOrderDetails',
            }"
        />
        <VerticalNavSectionTitle :item="{ heading: '주문 통합 조회' }" />
        <VerticalNavLink
            :item="{
                title: '주문 조회',
                to: '/orderViews',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '결제 조회',
                to: '/paymentViews',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '요리 조회',
                to: '/cookingViews',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '배달 조회',
                to: '/deliveryViews',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '요리 진행 상세 조회',
                to: '/cookingProgressDetails',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '주문 상태 통합 조회',
                to: '/orderStatusOverviews',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '결제 상태 요약',
                to: '/paymentStatusSummaries',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '배달 상태 상세 조회',
                to: '/deliveryStatusDetails',
            }"
        />
        <VerticalNavSectionTitle :item="{ heading: '프론트 엔드' }" />
    </ul>
</template>
