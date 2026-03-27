<template>

    <v-card outlined>
        <v-card-title>
            CreateOrder
        </v-card-title>

        <v-card-text>
            <Number label="CustomerId" v-model="value.customerId" :editMode="editMode"/>
            <CustomerProfile offline label="CustomerProfile" v-model="value.customerProfile" :editMode="editMode" @change="change"/>
            <OrderItemList offline label="OrderItems" v-model="value.orderItems" :editMode="editMode" @change="change"/>
            <Number label="TotalAmount" v-model="value.totalAmount" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="createOrder"
            >
                CreateOrder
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
    name: 'CreateOrderCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.customerId = 0;
        this.value.customerProfile = {};
        this.value.orderItems = [];
        this.value.totalAmount = 0;
    },
    watch: {
    },
    methods: {
        createOrder() {
            this.$emit('createOrder', this.value);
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

