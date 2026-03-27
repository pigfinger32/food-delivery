<template>
    <div>
        <Number
            label="AssignmentId"
            v-model="value.assignmentId"
            :editMode="editMode"
        />
        <Date
            label="AssignedAt"
            v-model="value.assignedAt"
            :editMode="editMode"
        />
        <DeliveryId
            offline
            label="DeliveryId"
            v-model="value.deliveryId"
            :editMode="editMode"
            @change="change"
        />
        <AssignmentStatus
            offline
            label="Status"
            v-model="value.status"
            :editMode="editMode"
            @change="change"
        />
        <RiderInfo
            offline
            label="RiderInfo"
            v-model="value.riderInfo"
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
    name: 'RiderAssignment',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "riderAssignments",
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
