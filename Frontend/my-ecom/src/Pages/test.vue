<template>
  <div class="row tab-inside-box-height">
    <div class="col-12 col-sm-6 col-md-4 col-lg-3">
      <div class="passport_upload">
        <div class="passport_upload_box ratio">
          <div v-if="previewImage">
            <img
              :src="previewImage"
              class="img-fluid"
              alt="Profile Image"
            />
          </div>
          <div v-else class="d-flex align-items-center align-self-center">
            <div class="w-100 text-center text-white placeholder-text">
              <img
                src="../../../assets/img/avtar_dummy.png"
                class="img-fluid"
                alt="Dummy Image"
              />
            </div>
          </div>  
          <!-- <img :src="bankDetails.chequeImage" v-if="bankDetails.chequeImage" class="img-fluid" /> -->
          <!-- <div v-else class="text-center text-muted">No image uploaded</div> -->

        </div>
       <span class="text-danger small">{{ errors.bankName }}</span>
        <div class=" text-center">
          <input type="file" ref="chequeInput" @change="handleChequeUpload" accept="image/*" class="d-none" />

          <button class="btn btn_css btn_primary_2 btn_medium mt-4 rounded-pill"
            @click="$refs.chequeInput.click()">Upload Cheque Image</button>
        </div>
        <div class="passport_upload_note">
          <ul class="">
            <li>Cheque Leaf upload is <span>Mandatory</span></li>
            <li>Upload a clear Image according to the demo</li>
            <!-- <li>Please enter details of an Indian savings bank account</li> -->
          </ul>
        </div>
      </div>
    </div>

    <div class="col-12 col-sm-6 col-md-8 col-lg-9">
      <div class="row g-4">

        <div class="col-12 col-sm-6 col-md-4 col-lg-4">
          <label class="form-label">Bank Name</label>
          <input type="text" class="form-control" placeholder="Enter your bank name" v-model="bankDetails.bankName">
          <span class="text-danger small">{{ errors.bankName }}</span>
        </div>

        <div class="col-12 col-sm-6 col-md-4 col-lg-4">
          <label class="form-label">Account Number</label>
          <input type="text" class="form-control" placeholder="Enter your account number"
            v-model="bankDetails.accountNumber">
            <span class="text-danger small">{{ errors.accountNumber }}</span>
        </div>

        <div class="col-12 col-sm-6 col-md-4 col-lg-4">
          <label class="form-label">Bank Details Status</label>
          <!-- <input type="email" class="form-control bank_status_v" placeholder="Enter your e-mail" value="Not verified"> -->
          <input type="email" class="form-control bank_status_nv" placeholder="Enter your e-mail" value="Not verified"
            v-model="bankDetails.status" v-if="bankDetails.status">
        </div>

        <div class="col-12 col-sm-6 col-md-4 col-lg-4">
          <label class="form-label">Account Holder Name</label>
          <input type="text" class="form-control" placeholder="Enter your account holder name"
            v-model="bankDetails.accountHolderName">
            <span class="text-danger small">{{ errors.accountHolderName }}</span>
        </div>

        <div class="col-12 col-sm-6 col-md-4 col-lg-4">
          <label class="form-label">IFSC</label>
          <input type="text" class="form-control" placeholder="Enter IFSC" v-model="bankDetails.ifsc">
          <span class="text-danger small">{{ errors.ifsc }}</span>
        </div>

        <div class="col-12 col-sm-6 col-md-4 col-lg-4" v-if="bankDetails.approverRemark">
          <label class="form-label">Approvers Remark</label>
          <textarea type="text" class="form-control" placeholder="Approvers remark" rows="5"
            v-model="bankDetails.approverRemark" ></textarea>
        </div>

        <div class="col-12 col-sm-6 col-md-4 col-lg-4">
          <label class="form-label">Branch Name</label>
          <input type="text" class="form-control" placeholder="Enter your branch name" v-model="bankDetails.branchName">
          <span class="text-danger small">{{ errors.branchName }}</span>
        </div>

        <div class="col-12">
          <div class="radio-check-box">
            <div class="check-radio-parent-box">
              <div class="form-check">
                <input type="checkbox" class="form-check-input" id="bank_conf" name="bank_conf-check-group" v-model="bankDetails.confirmationStatus">
                <label for="bank_conf" class="form-check-label">
                  I confirm the above-mentioned bank details are correct and I have no objection to receiving the amount from Carnival Support Services India Pvt. Ltd. in the mentioned bank account.
                </label>
              </div>
            </div>
          </div>
        
        </div>

      </div>
    </div>
  </div>
  <div class="profile_detail_btns">
    <div>
      <!-- <button class="btn btn_css btn_primary btn_medium">Add</button> -->
    </div>
    <div class="d-flex justify-content-end">
      <button class="btn btn_css btn_primary_border btn_medium" @click="gotoDocument">Back</button>
      <button class="btn btn_css btn_primary btn_medium ms-3"  @click="addBankDetails"  :disabled="!bankDetails.confirmationStatus" >Next</button>
    </div>
  </div>
  <!-- pop up -->
  <div class="modal fade" id="popupPassport" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" role="dialog"
    ref="popup">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <h1 class="modal-warning-title" v-if="modaltitle == 'Alert !' "><img src="../../../assets/img/alert-circle.svg">	{{modaltitle}}</h1>
          <h1 class="modal-title" v-if="modaltitle == 'Success' ">{{modaltitle}}</h1>
           <h1 class="modal-title" v-else>{{modaltitle}}</h1>
        </div>
        <div class="modal-body">
          <p class="note" v-html="modalmessage" ></p>
        </div>
        <div class="modal-footer justify-content-center">
          <button type="button" class="btn dark-btn-small" data-bs-dismiss="modal" @click="handleModalOk">OK</button>
          <!-- <button type="button" class="btn light-btn-small" data-bs-dismiss="modal">Cancel</button> -->
        </div>
      </div>
    </div>
  </div>
</template>
<script>
import ProfileService from '../../../../src/services/ProfileService';
import Swal from "sweetalert2";
import { Modal } from "bootstrap";


export default {
  data() {
    return {
      bankDetails: {
        bankName: "",
        accountNumber: "",
        status: "Not verified",
        accountHolderName: "",
        ifsc: "",
        approverRemark: "",
        branchName: "",
        // chequeImage: null,
        chequeUrl: "",
        signedUrl: "",
        originalFileName: "",
        confirmationStatus:false 
      },
       previewImage: null,
       userDetails: JSON.parse(localStorage.getItem("user")) || {},
      errors: {
      bankName: "",
      accountNumber: "",
      accountHolderName: "",
      ifsc: "",
      branchName: "",
      fileUpload: "",
      
    },
    modaltitle: "",
    modalmessage: "",
    };
  },
  mounted() {
    this.fetchBankDetails();
    this.popupModal = new Modal(this.$refs.popup); 
  },
 methods: {
  async addBankDetails() {

     if (!this.validateForm()) {
    return;  // stop execution
  }

    const userId = this.userDetails.id;  // if available in data or props
    const bankDetails = this.bankDetails;


    try {
      // 1 Upload cheque image
      const formData = new FormData();
      formData.append("file", bankDetails.chequeImage);
      formData.append("userId", userId);

      const response = await ProfileService.uploadChequeImage(formData);
      const chequeDetails = response.data;

      // Save the uploaded image URL in the object
      this.bankDetails.chequeImage = chequeDetails.fileURL;

      // 2 Now send all bank details
      const payload = {
        userid: userId,
        bank_name: this.bankDetails.bankName,
        branch_name: this.bankDetails.branchName,
        account_holder_name: this.bankDetails.accountHolderName,
        account_number: this.bankDetails.accountNumber,
        ifsc_code: this.bankDetails.ifsc,
        // approval_status: this.bankDetails.status,
        // approver_remark: this.bankDetails.approverRemark,
        filename: this.bankDetails.originalFileName,
        url: this.bankDetails.chequeImage,  
        confirmation_status:this.bankDetails.confirmationStatus   // depends on backend usage
      };

      const bankResponse = await ProfileService.addUserBankDetails(payload);

      if (bankResponse.status === 200) {
        Swal.fire({
          icon: "success",
          title: "Success!",
          text: "Bank details added successfully!",
          confirmButtonText: "OK",
          confirmButtonColor: "#3085d6"
        });
      }


    } catch (error) {
      console.error("Error:", error);
      alert("An error occurred while saving bank details.");
    }
  },



  gotoDocument() {
  const personalTab = document.getElementById('documents_pills_tab');
  if (personalTab) {
    personalTab.click();
  } else {
    console.warn('personal details tab not found');
  }
},



  validateForm() {
  let valid = true;

  // Reset old errors
  this.errors.bankName = "";
  this.errors.accountNumber = "";
  this.errors.accountHolderName = "";
  this.errors.ifsc = "";
  this.errors.branchName = "";
  this.errors.fileUpload = "";


 const file = this.bankDetails.chequeImage;

  if (!file) {
    this.errors.fileUpload = "Cheque image is required";
    valid = false;
  } else {
    const allowedTypes = ["image/jpeg", "image/jpg", "image/png"];

    if (!allowedTypes.includes(file.type)) {
      this.errors.fileUpload = "Only JPG, JPEG, and PNG formats are allowed.";
      valid = false;
    }
  }

  // Bank Name
  if (!this.bankDetails.bankName.trim()) {
    this.errors.bankName = "Bank name is required";
    valid = false;
  }

  // Account Number (International: 8 to 18 digits)
  const accRegex = /^[0-9]{8,18}$/;
  if (!accRegex.test(this.bankDetails.accountNumber)) {
    this.errors.accountNumber = "Enter valid account number (8–18 digits)";
    valid = false;
  }

  // Account Holder Name
  if (!this.bankDetails.accountHolderName.trim()) {
    this.errors.accountHolderName = "Account holder name is required";
    valid = false;
  }

  // IFSC validation (Indian standard)
  const ifscRegex = /^[A-Z]{4}0[A-Z0-9]{6}$/;
  if (!ifscRegex.test(this.bankDetails.ifsc)) {
    this.errors.ifsc = "Invalid IFSC code format";
    valid = false;
  }

  // Branch Name
  if (!this.bankDetails.branchName.trim()) {
  this.errors.branchName = "Branch name is required";
  valid = false;
}

  return valid;
},








  async fetchBankDetails() {
    const userId = this.userDetails.id;

    try {
      const response = await ProfileService.fetchUserBankDetails(userId);

      const data = response.data[0];
      console.log("Fetched bank details:", data);
     
      // Fill your form with fetched data
      this.bankDetails.bankName = data.bank_name;
      this.bankDetails.accountNumber = data.account_number;
      this.bankDetails.status = data.approval_status;
      this.bankDetails.accountHolderName = data.account_holder_name;
      this.bankDetails.ifsc = data.ifsc_code;
      this.bankDetails.branchName = data.branch_name;
      this.bankDetails.approverRemark = data.comments;
      this.bankDetails.chequeUrl = data.url;    // image URL from backend
      this.bankDetails.signedUrl = data.url1; 
      // this.bankDetails.chequeImage = data.url; 
      
      this.bankDetails.confirmationStatus = data.confirmation_status;
      this.previewImage = data.url1;

      // this.previewImage = signedUrl;   
      // console.log("this is the previewImage",this.previewImage);
                  // show preview on load

    } catch (err) {
      console.error(err);
    }
  },
 
handleChequeUpload(event) {
  const file = event.target.files[0];
  if (!file) return;

  const allowedExtensions = ["jpg", "jpeg", "png"];
  const ext = file.name.split(".").pop().toLowerCase();

  if (!allowedExtensions.includes(ext)) {
    this.modaltitle = "Alert !";
    this.modalmessage = "Invalid File. Only JPG, JPEG, PNG allowed.";

    this.popupModal.show();  // SHOW THE MODAL

    return;
  }

  // valid file
  this.bankDetails.originalFileName = file.name;
  // this.bankDetails.chequeImage = file;
  this.previewImage = URL.createObjectURL(file);
},

}

};
</script>


