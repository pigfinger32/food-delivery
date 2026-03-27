<template>

    <v-card outlined>
        <v-card-title>
            AcceptOrder
        </v-card-title>

        <v-card-text>
            <Number label="CookingOrderId" v-model="value.cookingOrderId" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="acceptOrder"
            >
                AcceptOrder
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
    name: 'AcceptOrderCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.cookingOrderId = 0;
    },
    watch: {
    },
    methods: {
        acceptOrder() {
            this.$emit('acceptOrder', this.value);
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

