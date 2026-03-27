<template>

    <v-card outlined>
        <v-card-title>
            StartDelivery
        </v-card-title>

        <v-card-text>
            <Number label="DeliveryId" v-model="value.deliveryId" :editMode="editMode"/>
            <Number label="RiderId" v-model="value.riderId" :editMode="editMode"/>
            <OrderId offline label="OrderId" v-model="value.orderId" :editMode="editMode" @change="change"/>
            <CookingOrderId offline label="CookingOrderId" v-model="value.cookingOrderId" :editMode="editMode" @change="change"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="startDelivery"
            >
                StartDelivery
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
    name: 'StartDeliveryCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.deliveryId = 0;
        this.value.riderId = 0;
        this.value.orderId = {};
        this.value.cookingOrderId = {};
    },
    watch: {
    },
    methods: {
        startDelivery() {
            this.$emit('startDelivery', this.value);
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

