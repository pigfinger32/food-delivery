<template>

    <v-card outlined>
        <v-card-title>
            RefundPaymentView
        </v-card-title>

        <v-card-text>
            <Number label="PaymentId" v-model="value.paymentId" :editMode="editMode"/>
            <Date label="PaymentRefundedAt" v-model="value.paymentRefundedAt" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="refundPaymentView"
            >
                RefundPaymentView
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
    name: 'RefundPaymentViewCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.paymentId = 0;
        this.value.paymentRefundedAt = '2026-03-27';
    },
    watch: {
    },
    methods: {
        refundPaymentView() {
            this.$emit('refundPaymentView', this.value);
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

