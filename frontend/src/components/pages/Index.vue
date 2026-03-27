<template>
  <v-container fluid>
    <v-row>
      <v-card
          v-for="(card, index) in cards"
          :key="index"
          class="mx-auto"
          style="height:300px; width:300px; margin-bottom:20px;"
          outlined
      >
        <v-list-item>
          <v-icon style="margin-top: 30%; margin-left: 37.5%;" color="primary" size="64">mdi-apps</v-icon>
        </v-list-item>
        <v-card-actions>
          <v-btn
              class="mx-auto"
              outlined
              rounded
              :to="card.link"
              style="font-weight:500; font-size:20px; border:solid 2px; max-width:250px; overflow:hidden; margin-top: 10%;"
          >
              {{ card.text }}
          </v-btn>
        </v-card-actions>
      </v-card>
    </v-row>
  </v-container>
</template>

<script>
export default {
  name: 'Index',
  data: () => ({
    cards: [
      {
          text: "배달",
          link: "/deliveries",
      },
      {
          text: "라이더 배정",
          link: "/riderAssignments",
      },
      {
          text: "배달 상태 조회",
          link: "/deliveryStatuses",
      },
      {
          text: "라이더 배차 목록",
          link: "/riderAssignmentLists",
      },
      {
          text: "주문",
          link: "/orders",
      },
      {
          text: "주문 상태 이력",
          link: "/orderStatusHistories",
      },
      {
          text: "주문 요약",
          link: "/orderSummaries",
      },
      {
          text: "상태 이력 로그 조회",
          link: "/statusHistoryLogs",
      },
      {
          text: "주문 상세",
          link: "/orderDetails",
      },
      {
          text: "요리 주문",
          link: "/cookingOrders",
      },
      {
          text: "조리 프로세스",
          link: "/cookingProcesses",
      },
      {
          text: "요리 프로세스 대시보드",
          link: "/cookingProcessDashboards",
      },
      {
          text: "요리 주문 목록",
          link: "/cookingOrderLists",
      },
      {
          text: "요리 주문 상세",
          link: "/cookingOrderDetails",
      },
      {
          text: "주문 조회",
          link: "/orderViews",
      },
      {
          text: "결제 조회",
          link: "/paymentViews",
      },
      {
          text: "요리 조회",
          link: "/cookingViews",
      },
      {
          text: "배달 조회",
          link: "/deliveryViews",
      },
      {
          text: "요리 진행 상세 조회",
          link: "/cookingProgressDetails",
      },
      {
          text: "주문 상태 통합 조회",
          link: "/orderStatusOverviews",
      },
      {
          text: "결제 상태 요약",
          link: "/paymentStatusSummaries",
      },
      {
          text: "배달 상태 상세 조회",
          link: "/deliveryStatusDetails",
      },
    ],
  }),
};
</script>
