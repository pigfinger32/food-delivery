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
                <v-btn style="margin-left: 5px;" @click="registerOrderViewDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 조회 등록
                </v-btn>
                <v-dialog v-model="registerOrderViewDialog" width="500">
                    <RegisterOrderView
                        @closeDialog="registerOrderViewDialog = false"
                        @registerOrderView="registerOrderView"
                    ></RegisterOrderView>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="completeOrderViewDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 조회 완료
                </v-btn>
                <v-dialog v-model="completeOrderViewDialog" width="500">
                    <CompleteOrderView
                        @closeDialog="completeOrderViewDialog = false"
                        @completeOrderView="completeOrderView"
                    ></CompleteOrderView>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="cancelOrderViewDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 조회 취소
                </v-btn>
                <v-dialog v-model="cancelOrderViewDialog" width="500">
                    <CancelOrderView
                        @closeDialog="cancelOrderViewDialog = false"
                        @cancelOrderView="cancelOrderView"
                    ></CancelOrderView>
                </v-dialog>
            </div>
            <OrderStatusOverview @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></OrderStatusOverview>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>CustomerId</th>
                        <th>OrderStatus</th>
                        <th>OrderCreatedAt</th>
                        <th>OrderCancelledAt</th>
                        <th>OrderCompletedAt</th>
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
                            <td class="whitespace-nowrap" label="CustomerId">{{ val.customerId }}</td>
                            <td class="whitespace-nowrap" label="OrderStatus">{{ val.orderStatus }}</td>
                            <td class="whitespace-nowrap" label="OrderCreatedAt">{{ val.orderCreatedAt }}</td>
                            <td class="whitespace-nowrap" label="OrderCancelledAt">{{ val.orderCancelledAt }}</td>
                            <td class="whitespace-nowrap" label="OrderCompletedAt">{{ val.orderCompletedAt }}</td>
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
                        <div style="color:white; font-size:17px; font-weight:700;">OrderView 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <OrderView :offline="offline"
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
                        <div style="color:white; font-size:17px; font-weight:700;">OrderView 수정</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <div>
                            <Number label="CustomerId" v-model="selectedRow.customerId" :editMode="true"/>
                            <Date label="OrderCreatedAt" v-model="selectedRow.orderCreatedAt" :editMode="true"/>
                            <Date label="OrderCancelledAt" v-model="selectedRow.orderCancelledAt" :editMode="true"/>
                            <Date label="OrderCompletedAt" v-model="selectedRow.orderCompletedAt" :editMode="true"/>
                            <OrderId offline label="OrderId" v-model="selectedRow.orderId" :editMode="true"/>
                            <OrderViewStatus offline label="OrderStatus" v-model="selectedRow.orderStatus" :editMode="true"/>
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
    name: 'orderViewGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'orderViews',
        registerOrderViewDialog: false,
        completeOrderViewDialog: false,
        cancelOrderViewDialog: false,
    }),
    watch: {
    },
    methods:{
        async registerOrderView(params){
            try{
                var path = "registerOrderView".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','RegisterOrderView 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.registerOrderViewDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async completeOrderView(params){
            try{
                var path = "completeOrderView".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','CompleteOrderView 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.completeOrderViewDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async cancelOrderView(params){
            try{
                var path = "cancelOrderView".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','CancelOrderView 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.cancelOrderViewDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>