<template>
    <div>
        <Number
            label="OrderId"
            v-model="value.orderId"
            :editMode="editMode"
        />
        <Number
            label="CustomerId"
            v-model="value.customerId"
            :editMode="editMode"
        />
        <Date
            label="CreatedAt"
            v-model="value.createdAt"
            :editMode="editMode"
        />
        <Date
            label="UpdatedAt"
            v-model="value.updatedAt"
            :editMode="editMode"
        />
        <String
            label="PaymentId"
            v-model="value.paymentId"
            :editMode="editMode"
        />
        <String
            label="PaymentStatus"
            v-model="value.paymentStatus"
            :editMode="editMode"
        />
        <div variant="outlined" class="my-2">
            <OrderItems v-model="orderItemsInput"
                offline
                label="OrderItems"
                :editMode="editMode"
                @change="change"
            />
            <v-row class="ma-0 pa-0 mt-2">
                <v-spacer></v-spacer>
                <v-btn @click="addOrderItemsList">OrderItems Add</v-btn>
            </v-row>
            <v-card v-if="value.orderItems.length > 0" variant="outlined" class="pa-4 mt-2">
                <v-card-sub-title>
                    OrderItems List
                </v-card-sub-title>
                <li v-for="(id, index) in value.orderItems" :key="index">
                    {{ id && id. ? id. : '' }}
                </li>
            </v-card>
        </div>
        <Number
            label="TotalAmount"
            v-model="value.totalAmount"
            :editMode="editMode"
        />
        <String
            label="CancelReason"
            v-model="value.cancelReason"
            :editMode="editMode"
        />
        <OrderStatus
            offline
            label="Status"
            v-model="value.status"
            :editMode="editMode"
            @change="change"
        />
        <CustomerProfile
            offline
            label="CustomerProfile"
            v-model="value.customerProfile"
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
    name: 'Order',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "orders",
        orderItemsInput: null,
        value: {
            orderItems: [],
        }
    }),
    created(){
    },
    computed:{
    },
    methods: {
        addOrderItemsList() {
            if (this.orderItemsInput !== null && this.orderItemsInput !== '') {
                this.value.orderItems.push(this.orderItemsInput);
                this.orderItemsInput = null; // null로 초기화
            }
        },
    },
}
</script>
