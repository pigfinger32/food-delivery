<template>

    <v-card outlined>
        <v-card-title>
            FinalizeOrderStatus
        </v-card-title>

        <v-card-text>
            <Number label="DeliveryId" v-model="value.deliveryId" :editMode="editMode"/>
            <OrderId offline label="OrderId" v-model="value.orderId" :editMode="editMode" @change="change"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="finalizeOrderStatus"
            >
                FinalizeOrderStatus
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
    name: 'FinalizeOrderStatusCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.deliveryId = 0;
        this.value.orderId = {};
    },
    watch: {
    },
    methods: {
        finalizeOrderStatus() {
            this.$emit('finalizeOrderStatus', this.value);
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

