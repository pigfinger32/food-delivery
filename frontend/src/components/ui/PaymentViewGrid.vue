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
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="approvePaymentViewDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>결제 정보 승인
                </v-btn>
                <v-dialog v-model="approvePaymentViewDialog" width="500">
                    <ApprovePaymentView
                        @closeDialog="approvePaymentViewDialog = false"
                        @approvePaymentView="approvePaymentView"
                    ></ApprovePaymentView>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="refundPaymentViewDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>결제 정보 환불
                </v-btn>
                <v-dialog v-model="refundPaymentViewDialog" width="500">
                    <RefundPaymentView
                        @closeDialog="refundPaymentViewDialog = false"
                        @refundPaymentView="refundPaymentView"
                    ></RefundPaymentView>
                </v-dialog>
            </div>
            <PaymentStatusSummary @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></PaymentStatusSummary>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>OrderId</th>
                        <th>PaymentStatus</th>
                        <th>PaymentApprovedAt</th>
                        <th>PaymentRefundedAt</th>
                        <th>PaymentAmount</th>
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
                            <td class="whitespace-nowrap" label="PaymentStatus">{{ val.paymentStatus }}</td>
                            <td class="whitespace-nowrap" label="PaymentApprovedAt">{{ val.paymentApprovedAt }}</td>
                            <td class="whitespace-nowrap" label="PaymentRefundedAt">{{ val.paymentRefundedAt }}</td>
                            <td class="whitespace-nowrap" label="PaymentAmount">{{ val.paymentAmount }}</td>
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
                        <div style="color:white; font-size:17px; font-weight:700;">PaymentView 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <PaymentView :offline="offline"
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
                        <div style="color:white; font-size:17px; font-weight:700;">PaymentView 수정</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <div>
                            <Number label="PaymentId" v-model="selectedRow.paymentId" :editMode="true"/>
                            <Date label="PaymentApprovedAt" v-model="selectedRow.paymentApprovedAt" :editMode="true"/>
                            <Date label="PaymentRefundedAt" v-model="selectedRow.paymentRefundedAt" :editMode="true"/>
                            <Number label="PaymentAmount" v-model="selectedRow.paymentAmount" :editMode="true"/>
                            <OrderId offline label="OrderId" v-model="selectedRow.orderId" :editMode="true"/>
                            <PaymentViewStatus offline label="PaymentStatus" v-model="selectedRow.paymentStatus" :editMode="true"/>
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
    name: 'paymentViewGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'paymentViews',
        approvePaymentViewDialog: false,
        refundPaymentViewDialog: false,
    }),
    watch: {
    },
    methods:{
        async approvePaymentView(params){
            try{
                var path = "approvePaymentView".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','ApprovePaymentView 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.approvePaymentViewDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async refundPaymentView(params){
            try{
                var path = "refundPaymentView".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','RefundPaymentView 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.refundPaymentViewDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>