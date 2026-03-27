<template>

    <v-card outlined>
        <v-card-title>
            FinishCooking
        </v-card-title>

        <v-card-text>
            <Number label="CookingProcessId" v-model="value.cookingProcessId" :editMode="editMode"/>
            <Number label="StoreOwnerId" v-model="value.storeOwnerId" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="finishCooking"
            >
                FinishCooking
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
    name: 'FinishCookingCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.cookingProcessId = 0;
        this.value.storeOwnerId = 0;
    },
    watch: {
    },
    methods: {
        finishCooking() {
            this.$emit('finishCooking', this.value);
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

