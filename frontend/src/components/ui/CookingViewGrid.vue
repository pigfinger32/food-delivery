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
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="finishCookingViewDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>요리 완료 조회 반영
                </v-btn>
                <v-dialog v-model="finishCookingViewDialog" width="500">
                    <FinishCookingView
                        @closeDialog="finishCookingViewDialog = false"
                        @finishCookingView="finishCookingView"
                    ></FinishCookingView>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="startCookingViewDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>요리 시작 조회 반영
                </v-btn>
                <v-dialog v-model="startCookingViewDialog" width="500">
                    <StartCookingView
                        @closeDialog="startCookingViewDialog = false"
                        @startCookingView="startCookingView"
                    ></StartCookingView>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="acceptOrderViewDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 수락 조회 반영
                </v-btn>
                <v-dialog v-model="acceptOrderViewDialog" width="500">
                    <AcceptOrderView
                        @closeDialog="acceptOrderViewDialog = false"
                        @acceptOrderView="acceptOrderView"
                    ></AcceptOrderView>
                </v-dialog>
            </div>
            <CookingProgressDetail @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></CookingProgressDetail>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>CookingStatus</th>
                        <th>CookingStartedAt</th>
                        <th>CookingFinishedAt</th>
                        <th>CookingOrderId</th>
                        <th>요리 주문</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="(val, idx) in value" 
                            @click="changeSelectedRow(val)"
                            :key="val"  
                            :style="val === selectedRow ? 'background-color: rgb(var(--v-theme-primary), 0.2) !important;':''"
                        >
                            <td class="font-semibold">{{ idx + 1 }}</td>
                            <td class="whitespace-nowrap" label="CookingStatus">{{ val.cookingStatus }}</td>
                            <td class="whitespace-nowrap" label="CookingStartedAt">{{ val.cookingStartedAt }}</td>
                            <td class="whitespace-nowrap" label="CookingFinishedAt">{{ val.cookingFinishedAt }}</td>
                            <td class="whitespace-nowrap" label="CookingOrderId">{{ val.cookingOrderId }}</td>
                            <td class="whitespace-nowrap" label="요리 주문">
                                <CookingOrderId :editMode="editMode" v-model="val.cookingOrderId"></CookingOrderId>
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
                        <div style="color:white; font-size:17px; font-weight:700;">CookingView 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <CookingView :offline="offline"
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
                        <div style="color:white; font-size:17px; font-weight:700;">CookingView 수정</div>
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
                            <Date label="CookingStartedAt" v-model="selectedRow.cookingStartedAt" :editMode="true"/>
                            <Date label="CookingFinishedAt" v-model="selectedRow.cookingFinishedAt" :editMode="true"/>
                            <CookingViewStatus offline label="CookingStatus" v-model="selectedRow.cookingStatus" :editMode="true"/>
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
    name: 'cookingViewGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'cookingViews',
        finishCookingViewDialog: false,
        startCookingViewDialog: false,
        acceptOrderViewDialog: false,
    }),
    watch: {
    },
    methods:{
        async finishCookingView(params){
            try{
                var path = "finishCookingView".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','FinishCookingView 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.finishCookingViewDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async startCookingView(params){
            try{
                var path = "startCookingView".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','StartCookingView 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.startCookingViewDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async acceptOrderView(params){
            try{
                var path = "acceptOrderView".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','AcceptOrderView 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.acceptOrderViewDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>