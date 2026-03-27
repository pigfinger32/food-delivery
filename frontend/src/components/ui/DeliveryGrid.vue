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
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="completeDeliveryDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>배달 완료 처리
                </v-btn>
                <v-dialog v-model="completeDeliveryDialog" width="500">
                    <CompleteDelivery
                        @closeDialog="completeDeliveryDialog = false"
                        @completeDelivery="completeDelivery"
                    ></CompleteDelivery>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="finalizeOrderStatusDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 상태 최종 완료
                </v-btn>
                <v-dialog v-model="finalizeOrderStatusDialog" width="500">
                    <FinalizeOrderStatus
                        @closeDialog="finalizeOrderStatusDialog = false"
                        @finalizeOrderStatus="finalizeOrderStatus"
                    ></FinalizeOrderStatus>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="startDeliveryDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>배달 시작
                </v-btn>
                <v-dialog v-model="startDeliveryDialog" width="500">
                    <StartDelivery
                        @closeDialog="startDeliveryDialog = false"
                        @startDelivery="startDelivery"
                    ></StartDelivery>
                </v-dialog>
            </div>
            <DeliveryStatus @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></DeliveryStatus>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>OrderId</th>
                        <th>RiderId</th>
                        <th>Status</th>
                        <th>StartedAt</th>
                        <th>CompletedAt</th>
                        <th>CreatedAt</th>
                        <th>UpdatedAt</th>
                        <th>CookingOrderId</th>
                        <th>요리 주문</th>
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
                            <td class="whitespace-nowrap" label="RiderId">{{ val.riderId }}</td>
                            <td class="whitespace-nowrap" label="Status">{{ val.status }}</td>
                            <td class="whitespace-nowrap" label="StartedAt">{{ val.startedAt }}</td>
                            <td class="whitespace-nowrap" label="CompletedAt">{{ val.completedAt }}</td>
                            <td class="whitespace-nowrap" label="CreatedAt">{{ val.createdAt }}</td>
                            <td class="whitespace-nowrap" label="UpdatedAt">{{ val.updatedAt }}</td>
                            <td class="whitespace-nowrap" label="CookingOrderId">{{ val.cookingOrderId }}</td>
                            <td class="whitespace-nowrap" label="요리 주문">
                                <CookingOrderId :editMode="editMode" v-model="val.cookingOrderId"></CookingOrderId>
                            </td>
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
                        <div style="color:white; font-size:17px; font-weight:700;">Delivery 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <Delivery :offline="offline"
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
                        <div style="color:white; font-size:17px; font-weight:700;">Delivery 수정</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <div>
                            <Number label="DeliveryId" v-model="selectedRow.deliveryId" :editMode="true"/>
                            <Number label="RiderId" v-model="selectedRow.riderId" :editMode="true"/>
                            <Date label="StartedAt" v-model="selectedRow.startedAt" :editMode="true"/>
                            <Date label="CompletedAt" v-model="selectedRow.completedAt" :editMode="true"/>
                            <Date label="CreatedAt" v-model="selectedRow.createdAt" :editMode="true"/>
                            <Date label="UpdatedAt" v-model="selectedRow.updatedAt" :editMode="true"/>
                            <OrderId offline label="OrderId" v-model="selectedRow.orderId" :editMode="true"/>
                            <DeliveryStatus offline label="Status" v-model="selectedRow.status" :editMode="true"/>
                            <CookingOrderId offline label="CookingOrderId" v-model="selectedRow.cookingOrderId" :editMode="true"/>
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
    name: 'deliveryGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'deliveries',
        completeDeliveryDialog: false,
        finalizeOrderStatusDialog: false,
        startDeliveryDialog: false,
    }),
    watch: {
    },
    methods:{
        async completeDelivery(params){
            try{
                var path = "completeDelivery".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','CompleteDelivery 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.completeDeliveryDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async finalizeOrderStatus(params){
            try{
                var path = "finalizeOrderStatus".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','FinalizeOrderStatus 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.finalizeOrderStatusDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async startDelivery(params){
            try{
                var path = "startDelivery".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','StartDelivery 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.startDeliveryDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>