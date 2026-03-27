<template>

    <v-card outlined>
        <v-card-title>
            CompleteDeliveryView
        </v-card-title>

        <v-card-text>
            <Number label="OrderId" v-model="value.orderId" :editMode="editMode"/>
            <Date label="DeliveryCompletedAt" v-model="value.deliveryCompletedAt" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="completeDeliveryView"
            >
                CompleteDeliveryView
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
    name: 'CompleteDeliveryViewCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.orderId = 0;
        this.value.deliveryCompletedAt = '2026-03-27';
    },
    watch: {
    },
    methods: {
        completeDeliveryView() {
            this.$emit('completeDeliveryView', this.value);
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

