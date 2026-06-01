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
        chequeImage: null,
        chequeUrl: "",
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
      signedUrl:"",
      url:"",
      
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

    // Check if cheque image exists
    
    try {
      // 1 Upload cheque image
      const formData = new FormData();
      if(bankDetails.chequeImage instanceof file){
        formData.append("file", bankDetails.chequeImage);
      }else{
        formData.append("file", bankDetails.url);
      }
      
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
      this.bankDetails.chequeImage = data.url;    // image URL from backend
      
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
  this.bankDetails.chequeImage = file;
  this.previewImage = URL.createObjectURL(file);
},

}

};
</script>
