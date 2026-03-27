<template>
    <v-container>
        <v-snackbar
            v-model="snackbar.status"
            :timeout="snackbar.timeout"
            :color="snackbar.color"
        >
            
            <v-btn style="margin-left: 80px;" text @click="snackbar.status = false">
                Close
            </v-btn>
        </v-snackbar>
        <div class="panel">
            <div class="gs-bundle-of-buttons" style="max-height:10vh;">
                <v-btn @click="addNewRow" @class="contrast-primary-text" small color="primary">
                    <v-icon small style="margin-left: -5px;">mdi-plus</v-icon>등록
                </v-btn>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="openEditDialog()" class="contrast-primary-text" small color="primary">
                    <v-icon small>mdi-pencil</v-icon>수정
                </v-btn>
                <v-btn style="margin-left: 5px;" @click="receiveOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 접수
                </v-btn>
                <v-dialog v-model="receiveOrderDialog" width="500">
                    <ReceiveOrder
                        @closeDialog="receiveOrderDialog = false"
                        @receiveOrder="receiveOrder"
                    ></ReceiveOrder>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="acceptOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 수락
                </v-btn>
                <v-dialog v-model="acceptOrderDialog" width="500">
                    <AcceptOrder
                        @closeDialog="acceptOrderDialog = false"
                        @acceptOrder="acceptOrder"
                    ></AcceptOrder>
                </v-dialog>
            </div>
            <CookingOrderList @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></CookingOrderList>
            <CookingOrderDetail @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></CookingOrderDetail>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>OrderId</th>
                        <th>StoreId</th>
                        <th>Status</th>
                        <th>AcceptedAt</th>
                        <th>PaymentStatus</th>
                        <th>CreatedAt</th>
                        <th>UpdatedAt</th>
                        <th>주문</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="(val, idx) in value" 
                            @click="changeSelectedRow(val)"
                            :key="val"  
                            :style="val === selectedRow ? 'background-color: rgb(var(--v-theme-primary), 0.2) !important;':''"
                        >
                            <td class="font-semibold">{{ idx + 1 }}</td>
                            <td class="whitespace-nowrap" label="OrderId">{{ val.orderId }}</td>
                            <td class="whitespace-nowrap" label="StoreId">{{ val.storeId }}</td>
                            <td class="whitespace-nowrap" label="Status">{{ val.status }}</td>
                            <td class="whitespace-nowrap" label="AcceptedAt">{{ val.acceptedAt }}</td>
                            <td class="whitespace-nowrap" label="PaymentStatus">{{ val.paymentStatus }}</td>
                            <td class="whitespace-nowrap" label="CreatedAt">{{ val.createdAt }}</td>
                            <td class="whitespace-nowrap" label="UpdatedAt">{{ val.updatedAt }}</td>
                            <td class="whitespace-nowrap" label="주문">
                                <OrderId :editMode="editMode" v-model="val.orderId"></OrderId>
                            </td>
                            <v-row class="ma-0 pa-4 align-center">
                                <v-spacer></v-spacer>
                                <Icon style="cursor: pointer;" icon="mi:delete" @click="deleteRow(val)" />
                            </v-row>
                        </tr>
                    </tbody>
                </v-table>
            </div>
        </div>
        <v-col>
            <v-dialog
                v-model="openDialog"
                transition="dialog-bottom-transition"
                width="35%"
            >
                <v-card>
                    <v-toolbar
                        color="primary"
                        class="elevation-0 pa-4"
                        height="50px"
                    >
                        <div style="color:white; font-size:17px; font-weight:700;">CookingOrder 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <CookingOrder :offline="offline"
                            :isNew="!value.idx"
                            :editMode="true"
                            :inList="false"
                            v-model="newValue"
                            @add="append"
                        />
                    </v-card-text>
                </v-card>
            </v-dialog>
            <v-dialog
                v-model="editDialog"
                transition="dialog-bottom-transition"
                width="35%"
            >
                <v-card>
                    <v-toolbar
                        color="primary"
                        class="elevation-0 pa-4"
                        height="50px"
                    >
                        <div style="color:white; font-size:17px; font-weight:700;">CookingOrder 수정</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <div>
                            <Number label="CookingOrderId" v-model="selectedRow.cookingOrderId" :editMode="true"/>
                            <Number label="StoreId" v-model="selectedRow.storeId" :editMode="true"/>
                            <Date label="AcceptedAt" v-model="selectedRow.acceptedAt" :editMode="true"/>
                            <String label="PaymentStatus" v-model="selectedRow.paymentStatus" :editMode="true"/>
                            <Date label="CreatedAt" v-model="selectedRow.createdAt" :editMode="true"/>
                            <Date label="UpdatedAt" v-model="selectedRow.updatedAt" :editMode="true"/>
                            <OrderId offline label="OrderId" v-model="selectedRow.orderId" :editMode="true"/>
                            <CookingStatus offline label="Status" v-model="selectedRow.status" :editMode="true"/>
                            <v-divider class="border-opacity-100 my-divider"></v-divider>
                            <v-layout row justify-end>
                                <v-btn
                                    width="64px"
                                    color="primary"
                                    @click="save"
                                >
                                    수정
                                </v-btn>
                            </v-layout>
                        </div>
                    </v-card-text>
                </v-card>
            </v-dialog>
        </v-col>
    </v-container>
</template>

<script>
import { ref } from 'vue';
import { useTheme } from 'vuetify';
import BaseGrid from '../base-ui/BaseGrid.vue'


export default {
    name: 'cookingOrderGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'cookingOrders',
        receiveOrderDialog: false,
        acceptOrderDialog: false,
    }),
    watch: {
    },
    methods:{
        async receiveOrder(params){
            try{
                var path = "receiveOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','ReceiveOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.receiveOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async acceptOrder(params){
            try{
                var path = "acceptOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','AcceptOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.acceptOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>