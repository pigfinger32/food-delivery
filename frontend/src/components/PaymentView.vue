<template>
    <div>
        <Number
            label="PaymentId"
            v-model="value.paymentId"
            :editMode="editMode"
        />
        <Date
            label="PaymentApprovedAt"
            v-model="value.paymentApprovedAt"
            :editMode="editMode"
        />
        <Date
            label="PaymentRefundedAt"
            v-model="value.paymentRefundedAt"
            :editMode="editMode"
        />
        <Number
            label="PaymentAmount"
            v-model="value.paymentAmount"
            :editMode="editMode"
        />
        <OrderId
            offline
            label="OrderId"
            v-model="value.orderId"
            :editMode="editMode"
            @change="change"
        />
        <PaymentViewStatus
            offline
            label="PaymentStatus"
            v-model="value.paymentStatus"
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
    name: 'PaymentView',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "paymentViews",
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
