<template>

    <v-card outlined>
        <v-card-title>
            RegisterOrderView
        </v-card-title>

        <v-card-text>
            <Number label="OrderId" v-model="value.orderId" :editMode="editMode"/>
            <Number label="CustomerId" v-model="value.customerId" :editMode="editMode"/>
            <Date label="OrderCreatedAt" v-model="value.orderCreatedAt" :editMode="editMode"/>
            <OrderViewStatus offline label="OrderStatus" v-model="value.orderStatus" :editMode="editMode" @change="change"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="registerOrderView"
            >
                RegisterOrderView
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
    name: 'RegisterOrderViewCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.orderId = 0;
        this.value.customerId = 0;
        this.value.orderCreatedAt = '2026-03-27';
        this.value.orderStatus = {};
    },
    watch: {
    },
    methods: {
        registerOrderView() {
            this.$emit('registerOrderView', this.value);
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

