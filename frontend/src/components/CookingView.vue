<template>
    <div>
        <Number
            label="OrderId"
            v-model="value.orderId"
            :editMode="editMode"
        />
        <Date
            label="CookingStartedAt"
            v-model="value.cookingStartedAt"
            :editMode="editMode"
        />
        <Date
            label="CookingFinishedAt"
            v-model="value.cookingFinishedAt"
            :editMode="editMode"
        />
        <CookingViewStatus
            offline
            label="CookingStatus"
            v-model="value.cookingStatus"
            :editMode="editMode"
            @change="change"
        />
        <CookingOrderId
            offline
            label="CookingOrderId"
            v-model="value.cookingOrderId"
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
    name: 'CookingView',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "cookingViews",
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
