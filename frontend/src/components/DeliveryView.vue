<template>
    <div>
        <Number
            label="OrderId"
            v-model="value.orderId"
            :editMode="editMode"
        />
        <Number
            label="RiderId"
            v-model="value.riderId"
            :editMode="editMode"
        />
        <Date
            label="DeliveryStartedAt"
            v-model="value.deliveryStartedAt"
            :editMode="editMode"
        />
        <Date
            label="DeliveryCompletedAt"
            v-model="value.deliveryCompletedAt"
            :editMode="editMode"
        />
        <DeliveryViewStatus
            offline
            label="DeliveryStatus"
            v-model="value.deliveryStatus"
            :editMode="editMode"
            @change="change"
        />
        <DeliveryId
            offline
            label="DeliveryId"
            v-model="value.deliveryId"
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
    name: 'DeliveryView',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "deliveryViews",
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
