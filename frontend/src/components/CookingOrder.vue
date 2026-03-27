<template>
    <div>
        <Number
            label="CookingOrderId"
            v-model="value.cookingOrderId"
            :editMode="editMode"
        />
        <Number
            label="StoreId"
            v-model="value.storeId"
            :editMode="editMode"
        />
        <Date
            label="AcceptedAt"
            v-model="value.acceptedAt"
            :editMode="editMode"
        />
        <String
            label="PaymentStatus"
            v-model="value.paymentStatus"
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
        <OrderId
            offline
            label="OrderId"
            v-model="value.orderId"
            :editMode="editMode"
            @change="change"
        />
        <CookingStatus
            offline
            label="Status"
            v-model="value.status"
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
    name: 'CookingOrder',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "cookingOrders",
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
