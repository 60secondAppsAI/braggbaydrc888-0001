
<template>
  <div class="content">
    <div class="row">

		<div class="col-8"></div>
	       <div class="col-auto search-col-div">
	        <!-- Header Search Input -->
	        <a-input-search class="header-search" :class="searchLoading ? 'loading' : ''" placeholder="Search by appName, databaseName, appDescription, UI stack, API stack…"
	          @search="onSearch" :loading='searchLoading' v-model="searchQuery">
	          <svg slot="prefix" width="16" height="16" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
	            <path fill-rule="evenodd" clip-rule="evenodd"
	              d="M8 4C5.79086 4 4 5.79086 4 8C4 10.2091 5.79086 12 8 12C10.2091 12 12 10.2091 12 8C12 5.79086 10.2091 4 8 4ZM2 8C2 4.68629 4.68629 2 8 2C11.3137 2 14 4.68629 14 8C14 9.29583 13.5892 10.4957 12.8907 11.4765L17.7071 16.2929C18.0976 16.6834 18.0976 17.3166 17.7071 17.7071C17.3166 18.0976 16.6834 18.0976 16.2929 17.7071L11.4765 12.8907C10.4957 13.5892 9.29583 14 8 14C4.68629 14 2 11.3137 2 8Z"
	              fill="#111827" />
	          </svg>
	        </a-input-search>
	        <!-- / Header Search Input -->
	      </div>
		</div>

      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Addresss</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalAddresss = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalAddresss">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Address</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="AddressId" type="text" placeholder="Enter AddressId" v-model="addressToAdd.addressId"></base-input>
  <base-input label="AddressLine1" type="text" placeholder="Enter AddressLine1" v-model="addressToAdd.addressLine1"></base-input>
  <base-input label="AddressLine2" type="text" placeholder="Enter AddressLine2" v-model="addressToAdd.addressLine2"></base-input>
  <base-input label="City" type="text" placeholder="Enter City" v-model="addressToAdd.city"></base-input>
  <base-input label="State" type="text" placeholder="Enter State" v-model="addressToAdd.state"></base-input>
  <base-input label="PostalCode" type="text" placeholder="Enter PostalCode" v-model="addressToAdd.postalCode"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Addresss</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="addresss" :row-key="record => record.AddressId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="addressId" slot-scope="dataIndex">
	              	<router-link  :to="`/address/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <AddressPictureView :addresss="addresss" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import AddressService from "../services/AddressService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import AddressPictureView from './AddressPictureView.vue';


const addresssColumns = [
  "addressId",
  "addressId"
]

export default {
  props: {
    addresss: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    AddressPictureView
  },

  data() {
    return {
      modalAddresss: false,
        isTableView: false,

      columns: [
        {
          title: 'Address Id',
		dataIndex: 'addressId',
          visible: true,
          scopedSlots: { customRender: 'addressId' },
          sorter: true
          //sorter: (a, b) => a.addressId - b.addressId,
          //sorter: (a, b) => a.addressId.localeCompare(b.addressId),
        },
        {
          title: 'Address Line1',
		dataIndex: 'addressLine1',
          visible: true,
          scopedSlots: { customRender: 'addressLine1' },
          sorter: true
          //sorter: (a, b) => a.addressLine1 - b.addressLine1,
          //sorter: (a, b) => a.addressLine1.localeCompare(b.addressLine1),
        },
        {
          title: 'Address Line2',
		dataIndex: 'addressLine2',
          visible: true,
          scopedSlots: { customRender: 'addressLine2' },
          sorter: true
          //sorter: (a, b) => a.addressLine2 - b.addressLine2,
          //sorter: (a, b) => a.addressLine2.localeCompare(b.addressLine2),
        },
        {
          title: 'City',
		dataIndex: 'city',
          visible: true,
          scopedSlots: { customRender: 'city' },
          sorter: true
          //sorter: (a, b) => a.city - b.city,
          //sorter: (a, b) => a.city.localeCompare(b.city),
        },
        {
          title: 'State',
		dataIndex: 'state',
          visible: true,
          scopedSlots: { customRender: 'state' },
          sorter: true
          //sorter: (a, b) => a.state - b.state,
          //sorter: (a, b) => a.state.localeCompare(b.state),
        },
        {
          title: 'Postal Code',
		dataIndex: 'postalCode',
          visible: true,
          scopedSlots: { customRender: 'postalCode' },
          sorter: true
          //sorter: (a, b) => a.postalCode - b.postalCode,
          //sorter: (a, b) => a.postalCode.localeCompare(b.postalCode),
        },
      ],
      pagination: {
        current: 1,
        pageSize: 50,
        total: 0,
        showSizeChanger: true,
        showQuickJumper: true,
        showTotal: (total) => `Total ${total} addresss`,
      },

      addresss: [],
      addressToAdd: {},

      addresssTable: {
        columns: [...addresssColumns],
        data: [],
      },

      // New properties for sorting and searching
      sortBy: 'addressId',           // Column to sort by
      sortOrder: 'desc',     // Sort order (asc or desc)
      searchQuery: '',      // Search query
      searchLoading: false, // Initialize searchLoading property
    };
  },

  watch: {
	  searchQuery: {
		handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
		immediate: true, // Trigger immediately when the component is mounted
      },
	  page(newPage) {
	    this.pagination.current = newPage;
	  },
	  totalElements(newTotal) {
	    this.pagination.total = newTotal;
	  },
	  pageSize(newSize) {
	    this.pagination.pageSize = newSize;
	  },
  },

  methods: {

    handleSearchQueryChanged() {
    	console.log("handleSearchQueryChanged CALLED FROM @search")
    	this.$root.$emit('searchQueryForAddresssChanged', this.searchQuery);
    },
    onSearch(value) {
      console.log(value);
      this.searchQuery = value; // Update searchQuery when the user types
    },

    async renderAddresssTable() {
      this.searchLoading = true; // Set searchLoading to true while fetching data
      this.searchLoading = false;

      this.pagination.total = this.totalElements;
      this.pagination.current = this.page;

      let addresssTableData = [];
      for (let i = 0; i < this.addresss.length; i++) {
        addresssTableData.push({
          id: i,
          addressId: this.addresss[i].addressId,
          addressId: this.addresss[i].addressId,
        });

      }
      this.searchLoading = false;
    },

    handleSizeChange(_current, size) {
      const pageSize = Number(size) || this.pagination.pageSize;

      this.pagination.pageSize = pageSize;
      this.pagination.current = 1;

      const pageZero = this.pagination.current - 1; // 0 is first page
      this.$emit('get-all-addresss', this.sortBy, this.sortOrder, pageZero, pageSize);
    },

	async onTableChange(arg1, arg2, arg3) {
	  // 1) TOP <a-pagination> branch: @change(page, pageSize) or @showSizeChange(current, size)
	  if (Number.isFinite(arg1)) {
	    const page = Number(arg1);
	    const size = Number(arg2);
	
	    if (Number.isFinite(page)) this.pagination.current = page;
	    if (Number.isFinite(size)) this.pagination.pageSize = size;
	
	  // 2) TABLE branch: @change(paginationObj, filters, sorter)
	  } else if (arg3 && typeof arg3 === 'object') {
	    const sorter = arg3 || {};
	    if (sorter.field) {
	      // Normalize sorter.order; if cleared, flip to next sensible state
	      const isNewField = sorter.field !== this.sortBy;
	      const next =
	        sorter.order === 'ascend'  ? 'asc'  :
	        sorter.order === 'descend' ? 'desc' :
	        isNewField                 ? 'asc'  : (this.sortOrder === 'asc' ? 'desc' : 'asc');
	
	      this.sortBy = sorter.field;
	      this.sortOrder = next;
	    }
	
	    // Even with :pagination="false", Ant Table still passes a pagination obj sometimes.
	    // Only read it if present and sane.
	    const p = arg1;
	    if (p && typeof p === 'object') {
	      if (Number.isFinite(Number(p.current))) this.pagination.current = Number(p.current);
	      if (Number.isFinite(Number(p.pageSize))) this.pagination.pageSize = Number(p.pageSize);
	    }
	  }
	
	  // Emit/fetch using unified state
	  const current = Number(this.pagination.current) || 1;
	  const size = Number(this.pagination.pageSize) || 50;
	
	  this.$emit('get-all-addresss', this.sortBy, this.sortOrder, current - 1, size);
	},

	initializeColumns() {
        this.columns = this.columns.filter(item => item.visible);
    },

    routingToUserDetail(id) {
      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
    },
    routingToProductDetail(id) {
      this.$router.push({ name: 'ProductDetail', params: { productId: id.toString() }})
    },
    routingToCategoryDetail(id) {
      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
    },
    routingToOrderDetail(id) {
      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
    },
    routingToOrderItemDetail(id) {
      this.$router.push({ name: 'OrderItemDetail', params: { orderItemId: id.toString() }})
    },
    routingToReviewDetail(id) {
      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
    },
    routingToPaymentDetail(id) {
      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
    },
    routingToCartDetail(id) {
      this.$router.push({ name: 'CartDetail', params: { cartId: id.toString() }})
    },
    routingToCartItemDetail(id) {
      this.$router.push({ name: 'CartItemDetail', params: { cartItemId: id.toString() }})
    },
    routingToAddressDetail(id) {
      this.$router.push({ name: 'AddressDetail', params: { addressId: id.toString() }})
    },
    routingToBidDetail(id) {
      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
    },
    routingToAuctionDetail(id) {
      this.$router.push({ name: 'AuctionDetail', params: { auctionId: id.toString() }})
    },
    routingToShippingDetail(id) {
      this.$router.push({ name: 'ShippingDetail', params: { shippingId: id.toString() }})
    },
    routingToMessageDetail(id) {
      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
    },
    routingToNotificationDetail(id) {
      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
    },
    routingToWishlistDetail(id) {
      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
    },
    routingToWishlistItemDetail(id) {
      this.$router.push({ name: 'WishlistItemDetail', params: { wishlistItemId: id.toString() }})
    },
    routingToTransactionDetail(id) {
      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
    },
    routingToFeedbackDetail(id) {
      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
    },
    routingToInvoiceDetail(id) {
      this.$router.push({ name: 'InvoiceDetail', params: { invoiceId: id.toString() }})
    },
    
    toggleView() {
      this.isTableView = !this.isTableView;
    },
	
	async handleAddSubmitted() {
      this.modalAddresss = false;

      const currentDate = new Date().getTime();
      this.addressToAdd.created = currentDate;

      const jsonData = JSON.stringify(this.addressToAdd);
      console.log(jsonData);
      
      const res = await AddressService.addAddress(jsonData);

      if (res.status === 200) {
        this.$notify({
          component: NotificationTemplate,
          icon: "tim-icons icon-bell-55",
          type: "success",
          timeout: 3000,
        });
      }
	},
	
	formatTime(dateString) {
      if(dateString !== null){
        const date = new Date(dateString);
      return `${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}-${date.getFullYear()} ${date.getHours().toString().padStart(2, '0')}:${date.getMinutes().toString().padStart(2, '0')} EST`;
      }
      // Format the date here as needed, for example:
    },  
    
	formatDate(dateString) {
		if (dateString !== null) {
		    const date = new Date(dateString);
		    const months = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
		    const day = String(date.getDate()).padStart(2, '0');
		    const monthAbbreviation = months[date.getMonth()];
		    const year = date.getFullYear();
		    return `${day} ${monthAbbreviation} ${year}`;
		}
		// Handle the case when dateString is null or invalid
		return '';
	},
	
},
	computed: {
	  // feed the table columns with a UI sort state
	  columnsBound() {
	    const uiOrder = this.sortOrder === 'asc' ? 'ascend' : 'descend';
	    return this.columns
	      .filter(c => c.visible)
	      .map(c => ({
	        ...c,
	        key: c.key || c.dataIndex,
	        sorter: c.sorter ?? true,
	        sortDirections: ['ascend', 'descend'],   // no cleared state
	        sortOrder: c.dataIndex === this.sortBy ? uiOrder : null,
	      }));
	  },
	},
  mounted() {
  	this.initializeColumns();
    this.renderAddresssTable();
  }
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.address-link {
	color: #11ba81;
}

</style>
