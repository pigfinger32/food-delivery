<template>
    <div>
        <Number
            label="HistoryId"
            v-model="value.historyId"
            :editMode="editMode"
        />
        <Date
            label="ChangedAt"
            v-model="value.changedAt"
            :editMode="editMode"
        />
        <String
            label="ChangeReason"
            v-model="value.changeReason"
            :editMode="editMode"
        />
        <OrderId
            offline
            label="OrderId"
            v-model="value.orderId"
            :editMode="editMode"
            @change="change"
        />
        <OrderStatus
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
    name: 'OrderStatusHistory',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "orderStatusHistories",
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
