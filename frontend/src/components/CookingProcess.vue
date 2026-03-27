<template>
    <div>
        <Number
            label="CookingProcessId"
            v-model="value.cookingProcessId"
            :editMode="editMode"
        />
        <Date
            label="StartedAt"
            v-model="value.startedAt"
            :editMode="editMode"
        />
        <Date
            label="FinishedAt"
            v-model="value.finishedAt"
            :editMode="editMode"
        />
        <Number
            label="StoreOwnerId"
            v-model="value.storeOwnerId"
            :editMode="editMode"
        />
        <Boolean
            label="DeliveryCalled"
            v-model="value.deliveryCalled"
            :editMode="editMode"
        />
        <Date
            label="DeliveryCalledAt"
            v-model="value.deliveryCalledAt"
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
        <CookingOrderId
            offline
            label="CookingOrderId"
            v-model="value.cookingOrderId"
            :editMode="editMode"
            @change="change"
        />
        <ProcessStep
            offline
            label="ProcessStatus"
            v-model="value.processStatus"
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
    name: 'CookingProcess',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "cookingProcesses",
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
