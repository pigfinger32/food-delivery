<template>
    <div>
        <Number
            label="CustomerId"
            v-model="value.customerId"
            :editMode="editMode"
        />
        <Date
            label="OrderCreatedAt"
            v-model="value.orderCreatedAt"
            :editMode="editMode"
        />
        <Date
            label="OrderCancelledAt"
            v-model="value.orderCancelledAt"
            :editMode="editMode"
        />
        <Date
            label="OrderCompletedAt"
            v-model="value.orderCompletedAt"
            :editMode="editMode"
        />
        <OrderId
            offline
            label="OrderId"
            v-model="value.orderId"
            :editMode="editMode"
            @change="change"
        />
        <OrderViewStatus
            offline
            label="OrderStatus"
            v-model="value.orderStatus"
            :editMode="editMode"
            @change="change"
        />
        <v-row class="ma-0 pa-0">
            <v-spacer></v-spacer>
            <v-btn width="64px" color="primary" @click="save">
                저장
            </v-btn>
        </v-row>
    </div>
</template>


<script>
import BaseEntity from './base-ui/BaseEntity.vue'

export default {
    name: 'OrderView',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "orderViews",
        value: {
        }
    }),
    created(){
    },
    computed:{
    },
    methods: {
    },
}
</script>
