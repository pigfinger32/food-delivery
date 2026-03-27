<template>

    <v-card outlined>
        <v-card-title>
            ApprovePaymentView
        </v-card-title>

        <v-card-text>
            <Number label="PaymentId" v-model="value.paymentId" :editMode="editMode"/>
            <Number label="OrderId" v-model="value.orderId" :editMode="editMode"/>
            <Number label="PaymentAmount" v-model="value.paymentAmount" :editMode="editMode"/>
            <Date label="PaymentApprovedAt" v-model="value.paymentApprovedAt" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="approvePaymentView"
            >
                ApprovePaymentView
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
    name: 'ApprovePaymentViewCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.paymentId = 0;
        this.value.orderId = 0;
        this.value.paymentAmount = 0;
        this.value.paymentApprovedAt = '2026-03-27';
    },
    watch: {
    },
    methods: {
        approvePaymentView() {
            this.$emit('approvePaymentView', this.value);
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

