<template>

    <v-card outlined>
        <v-card-title>
            StartDeliveryView
        </v-card-title>

        <v-card-text>
            <Number label="OrderId" v-model="value.orderId" :editMode="editMode"/>
            <Number label="DeliveryId" v-model="value.deliveryId" :editMode="editMode"/>
            <Number label="RiderId" v-model="value.riderId" :editMode="editMode"/>
            <Date label="DeliveryStartedAt" v-model="value.deliveryStartedAt" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="startDeliveryView"
            >
                StartDeliveryView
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
    name: 'StartDeliveryViewCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.orderId = 0;
        this.value.deliveryId = 0;
        this.value.riderId = 0;
        this.value.deliveryStartedAt = '2026-03-27';
    },
    watch: {
    },
    methods: {
        startDeliveryView() {
            this.$emit('startDeliveryView', this.value);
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

