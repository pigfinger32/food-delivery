<template>

    <v-card outlined>
        <v-card-title>
            ReceiveOrder
        </v-card-title>

        <v-card-text>
            <OrderId offline label="OrderId" v-model="value.orderId" :editMode="editMode" @change="change"/>
            <Number label="StoreId" v-model="value.storeId" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="receiveOrder"
            >
                ReceiveOrder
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
    name: 'ReceiveOrderCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.orderId = {};
        this.value.storeId = 0;
    },
    watch: {
    },
    methods: {
        receiveOrder() {
            this.$emit('receiveOrder', this.value);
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

