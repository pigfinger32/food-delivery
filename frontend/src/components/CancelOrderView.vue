<template>

    <v-card outlined>
        <v-card-title>
            CancelOrderView
        </v-card-title>

        <v-card-text>
            <Number label="OrderId" v-model="value.orderId" :editMode="editMode"/>
            <Date label="OrderCancelledAt" v-model="value.orderCancelledAt" :editMode="editMode"/>
            <OrderViewStatus offline label="OrderStatus" v-model="value.orderStatus" :editMode="editMode" @change="change"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="cancelOrderView"
            >
                CancelOrderView
            </v-btn>
            
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="close"
            >
                Close
            </v-btn>
        </v-card-actions>
    </v-card>

</template>

<script>

export default {
    name: 'CancelOrderViewCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.orderId = 0;
        this.value.orderCancelledAt = '2026-03-27';
        this.value.orderStatus = {};
    },
    watch: {
    },
    methods: {
        cancelOrderView() {
            this.$emit('cancelOrderView', this.value);
        },
        close() {
            this.$emit('closeDialog');
        },
        change() {
            this.$emit("update:modelValue", this.value);
        },
    }
}
</script>

