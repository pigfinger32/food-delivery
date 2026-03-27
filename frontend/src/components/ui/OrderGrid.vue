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
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="updateOrderStatusDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 상태 수정
                </v-btn>
                <v-dialog v-model="updateOrderStatusDialog" width="500">
                    <UpdateOrderStatus
                        @closeDialog="updateOrderStatusDialog = false"
                        @updateOrderStatus="updateOrderStatus"
                    ></UpdateOrderStatus>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="cancelOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 취소
                </v-btn>
                <v-dialog v-model="cancelOrderDialog" width="500">
                    <CancelOrder
                        @closeDialog="cancelOrderDialog = false"
                        @cancelOrder="cancelOrder"
                    ></CancelOrder>
                </v-dialog>
                <v-btn style="margin-left: 5px;" @click="createOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 생성
                </v-btn>
                <v-dialog v-model="createOrderDialog" width="500">
                    <CreateOrder
                        @closeDialog="createOrderDialog = false"
                        @createOrder="createOrder"
                    ></CreateOrder>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="completeOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 완료
                </v-btn>
                <v-dialog v-model="completeOrderDialog" width="500">
                    <CompleteOrder
                        @closeDialog="completeOrderDialog = false"
                        @completeOrder="completeOrder"
                    ></CompleteOrder>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="confirmOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 확인
                </v-btn>
                <v-dialog v-model="confirmOrderDialog" width="500">
                    <ConfirmOrder
                        @closeDialog="confirmOrderDialog = false"
                        @confirmOrder="confirmOrder"
                    ></ConfirmOrder>
                </v-dialog>
            </div>
            <OrderSummary @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></OrderSummary>
            <OrderDetail @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></OrderDetail>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>CustomerId</th>
                        <th>Status</th>
                        <th>CreatedAt</th>
                        <th>UpdatedAt</th>
                        <th>PaymentId</th>
                        <th>PaymentStatus</th>
                        <th>OrderItems</th>
                        <th>TotalAmount</th>
                        <th>CancelReason</th>
                        <th>CustomerProfile</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="(val, idx) in value" 
                            @click="changeSelectedRow(val)"
                            :key="val"  
                            :style="val === selectedRow ? 'background-color: rgb(var(--v-theme-primary), 0.2) !important;':''"
                        >
                            <td class="font-semibold">{{ idx + 1 }}</td>
                            <td class="whitespace-nowrap" label="CustomerId">{{ val.customerId }}</td>
                            <td class="whitespace-nowrap" label="Status">{{ val.status }}</td>
                            <td class="whitespace-nowrap" label="CreatedAt">{{ val.createdAt }}</td>
                            <td class="whitespace-nowrap" label="UpdatedAt">{{ val.updatedAt }}</td>
                            <td class="whitespace-nowrap" label="PaymentId">{{ val.paymentId }}</td>
                            <td class="whitespace-nowrap" label="PaymentStatus">{{ val.paymentStatus }}</td>
                            <td class="whitespace-nowrap" label="OrderItems">
                                <span v-for="(name, index) in val.orderItems" :key="index">
                                    {{ name }}<br>
                                </span>
                            </td>
                            <td class="whitespace-nowrap" label="TotalAmount">{{ val.totalAmount }}</td>
                            <td class="whitespace-nowrap" label="CancelReason">{{ val.cancelReason }}</td>
                            <td class="whitespace-nowrap" label="CustomerProfile">{{ val.customerProfile }}</td>
                            <v-row class="ma-0 pa-4 align-center">
                                <v-spacer></v-spacer>
                                <Icon style="cursor: pointer;" icon="mi:delete" @click="deleteRow(val)" />
                            </v-row>
                        </tr>
                    </tbody>
                </v-table>
            </div>
            <OrderItemDetailGrid style="margin-top: 20px;" label="OrderItems" offline v-if="selectedRow" v-model="selectedRow.orderItems" :selectedRow="selectedRow"/>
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
                        <div style="color:white; font-size:17px; font-weight:700;">Order 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <Order :offline="offline"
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
                        <div style="color:white; font-size:17px; font-weight:700;">Order 수정</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <div>
                            <Number label="OrderId" v-model="selectedRow.orderId" :editMode="true"/>
                            <Number label="CustomerId" v-model="selectedRow.customerId" :editMode="true"/>
                            <Date label="CreatedAt" v-model="selectedRow.createdAt" :editMode="true"/>
                            <Date label="UpdatedAt" v-model="selectedRow.updatedAt" :editMode="true"/>
                            <String label="PaymentId" v-model="selectedRow.paymentId" :editMode="true"/>
                            <String label="PaymentStatus" v-model="selectedRow.paymentStatus" :editMode="true"/>
                            <Number label="TotalAmount" v-model="selectedRow.totalAmount" :editMode="true"/>
                            <String label="CancelReason" v-model="selectedRow.cancelReason" :editMode="true"/>
                            <OrderStatus offline label="Status" v-model="selectedRow.status" :editMode="true"/>
                            <CustomerProfile offline label="CustomerProfile" v-model="selectedRow.customerProfile" :editMode="true"/>
                            <OrderItemDetailGrid label="OrderItems" offline v-model="selectedRow.orderItems" :editMode="true"/>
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
    name: 'orderGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'orders',
        updateOrderStatusDialog: false,
        cancelOrderDialog: false,
        createOrderDialog: false,
        completeOrderDialog: false,
        confirmOrderDialog: false,
    }),
    watch: {
    },
    methods:{
        async updateOrderStatus(params){
            try{
                var path = "updateOrderStatus".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','UpdateOrderStatus 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.updateOrderStatusDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async cancelOrder(params){
            try{
                var path = "cancelOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','CancelOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.cancelOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async createOrder(params){
            try{
                var path = "createOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','CreateOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.createOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async completeOrder(params){
            try{
                var path = "completeOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','CompleteOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.completeOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async confirmOrder(params){
            try{
                var path = "confirmOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','ConfirmOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.confirmOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>