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
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="startCookingDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>요리 시작
                </v-btn>
                <v-dialog v-model="startCookingDialog" width="500">
                    <StartCooking
                        @closeDialog="startCookingDialog = false"
                        @startCooking="startCooking"
                    ></StartCooking>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="finishCookingDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>요리 완료
                </v-btn>
                <v-dialog v-model="finishCookingDialog" width="500">
                    <FinishCooking
                        @closeDialog="finishCookingDialog = false"
                        @finishCooking="finishCooking"
                    ></FinishCooking>
                </v-dialog>
            </div>
            <CookingProcessDashboard @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></CookingProcessDashboard>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>CookingOrderId</th>
                        <th>StartedAt</th>
                        <th>FinishedAt</th>
                        <th>ProcessStatus</th>
                        <th>StoreOwnerId</th>
                        <th>DeliveryCalled</th>
                        <th>DeliveryCalledAt</th>
                        <th>CreatedAt</th>
                        <th>UpdatedAt</th>
                        <th>DeliveryId</th>
                        <th>요리 주문</th>
                        <th>배달</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="(val, idx) in value" 
                            @click="changeSelectedRow(val)"
                            :key="val"  
                            :style="val === selectedRow ? 'background-color: rgb(var(--v-theme-primary), 0.2) !important;':''"
                        >
                            <td class="font-semibold">{{ idx + 1 }}</td>
                            <td class="whitespace-nowrap" label="CookingOrderId">{{ val.cookingOrderId }}</td>
                            <td class="whitespace-nowrap" label="StartedAt">{{ val.startedAt }}</td>
                            <td class="whitespace-nowrap" label="FinishedAt">{{ val.finishedAt }}</td>
                            <td class="whitespace-nowrap" label="ProcessStatus">{{ val.processStatus }}</td>
                            <td class="whitespace-nowrap" label="StoreOwnerId">{{ val.storeOwnerId }}</td>
                            <td class="whitespace-nowrap" label="DeliveryCalled">{{ val.deliveryCalled }}</td>
                            <td class="whitespace-nowrap" label="DeliveryCalledAt">{{ val.deliveryCalledAt }}</td>
                            <td class="whitespace-nowrap" label="CreatedAt">{{ val.createdAt }}</td>
                            <td class="whitespace-nowrap" label="UpdatedAt">{{ val.updatedAt }}</td>
                            <td class="whitespace-nowrap" label="DeliveryId">{{ val.deliveryId }}</td>
                            <td class="whitespace-nowrap" label="요리 주문">
                                <CookingOrderId :editMode="editMode" v-model="val.cookingOrderId"></CookingOrderId>
                            </td>
                            <td class="whitespace-nowrap" label="배달">
                                <DeliveryId :editMode="editMode" v-model="val.deliveryId"></DeliveryId>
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
                        <div style="color:white; font-size:17px; font-weight:700;">CookingProcess 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <CookingProcess :offline="offline"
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
                        <div style="color:white; font-size:17px; font-weight:700;">CookingProcess 수정</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <div>
                            <Number label="CookingProcessId" v-model="selectedRow.cookingProcessId" :editMode="true"/>
                            <Date label="StartedAt" v-model="selectedRow.startedAt" :editMode="true"/>
                            <Date label="FinishedAt" v-model="selectedRow.finishedAt" :editMode="true"/>
                            <Number label="StoreOwnerId" v-model="selectedRow.storeOwnerId" :editMode="true"/>
                            <Boolean label="DeliveryCalled" v-model="selectedRow.deliveryCalled" :editMode="true"/>
                            <Date label="DeliveryCalledAt" v-model="selectedRow.deliveryCalledAt" :editMode="true"/>
                            <Date label="CreatedAt" v-model="selectedRow.createdAt" :editMode="true"/>
                            <Date label="UpdatedAt" v-model="selectedRow.updatedAt" :editMode="true"/>
                            <CookingOrderId offline label="CookingOrderId" v-model="selectedRow.cookingOrderId" :editMode="true"/>
                            <ProcessStep offline label="ProcessStatus" v-model="selectedRow.processStatus" :editMode="true"/>
                            <DeliveryId offline label="DeliveryId" v-model="selectedRow.deliveryId" :editMode="true"/>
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
    name: 'cookingProcessGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'cookingProcesses',
        startCookingDialog: false,
        finishCookingDialog: false,
    }),
    watch: {
    },
    methods:{
        async startCooking(params){
            try{
                var path = "startCooking".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','StartCooking 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.startCookingDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async finishCooking(params){
            try{
                var path = "finishCooking".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','FinishCooking 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.finishCookingDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>