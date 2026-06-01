<template>
  <div class="row tab-inside-box-height">
    <loading-overlay :active="loading" :is-full-page="true" :loader="loader" />

    <!-- <div class="col-12 col-sm-6 col-md-4 col-lg-4 ss_country_selection">
      <label class="form-label">Country of Issue <span class="red">*</span></label>
      <div class="country_issue_radio">
        <div class="form-check">
          <input class="form-check-input radio_input" type="radio" name="country_radio1" id="india_radio1"
            value="India" v-model="formData.countryOfissue">
          <label class="form-check-label mb-0" for="india_radio1">
            India
          </label>
        </div>
        <div class="form-check">
          <input class="form-check-input radio_input" type="radio" name="country_radio1" id="other_radio1"
            value="Other" v-model="formData.countryOfissue">
          <label class="form-check-label mb-0" for="other_radio1">
            Other
          </label>
        </div>
      </div>
    </div> -->

    <!-- <div class="col-12 col-sm-6 col-md-4 col-lg-4 ss_country_selection">
      <label class="form-label">Country of Issue <span class="red">*</span></label>
      <select class="form-select">
        <option value="">--Select Country--</option>
        <option value="">a</option>
        <option value="">s</option>
        <option value="">c</option>
      </select>
      <span class="error-msg">Please Select Country</span>
    </div> -->

    <div class="col-12 col-sm-6 col-md-4 col-lg-3">

      <div class="passport_upload">
        <div class="passport_upload_box ratio">
          <div v-if="result.dataURL && result.blobURL">
            <img :src="result.dataURL" class="img-fluid">
          </div>
          <div v-else-if="formData.path && formData.path.trim() !== ''">
            <img :src="formData.path" class="img-fluid">
          </div>
          <div v-else-if="!profileLoaded" class="passport-placeholder"></div>
          <div class="d-flex align-items-center align-self-center" v-else>
            <div class="w-100 text-center text-white placeholder-text">
              <img src="../../../assets/img/passport_sample.png" class="img-fluid">
            </div>
          </div>

          <!-- Hidden file input -->
          <input class="upload_file_input" ref="uploadInput" type="file"
            accept="image/jpg, image/jpeg, image/png, image/gif " @change="selectFile" />
        </div>

        <div class="passport_upload_btn text-center">
          <!-- Button to Open Cropper -->

          <button class="btn btn_css btn_primary_2 btn_medium mt-4 rounded-pill mx-auto"
            @click="triggerFileSelect">Upload Passport</button>

          <!-- Add save button -->
          <!-- <button v-if="result.dataURL && result.blobURL"
            class="btn btn_css btn_primary_2 btn_medium mt-4 ms-2 rounded-pill" @click="handleSave">
            Save
          </button> -->

        </div>
        <div class="passport_upload_note">
          <ul class="">
            <li>Passport upload is optional but recommended for faster verification.</li>
            <li>Upload a clear Image according to the demo</li>
            <li>Maximum file size: <span>5MB</span></li>
          </ul>
        </div>
      </div>
    </div>

    <div class="col-12 col-sm-6 col-md-8 col-lg-9">
      <div class="row g-4">
        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Select Nationality <span class="red">*</span></label>
          <!-- <select class="form-select" v-model="formData.nationality" :disabled="!isPassPortUploaded"> -->
          <select class="form-select" v-model="formData.nationality">
            <option value="">--Select Nationality--</option>
            <option v-for="nationality in nationalities" :key="nationality.id" :value="nationality.nationalityName">
              {{ nationality.nationalityName }}
            </option>
          </select>
          <!-- <span class="error-msg" v-if="!formData.countryOfissue" >Please Select Nationality</span> -->
        </div>

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Country of Issue <span class="red">*</span></label>
          <!-- <select class="form-select" v-model="formData.countryOfissue" :disabled="!isPassPortUploaded"> -->
          <select class="form-select" v-model="formData.countryOfissue">
            <option value="">--Select Country--</option>
            <option v-for="country in countries" :key="country.id" :value="country.CountryName">
              {{ country.CountryName }}
            </option>
          </select>
          <!-- <span class="error-msg" v-if="!formData.countryOfissue" >Please Select Nationality</span> -->
        </div>

        <!-- <div class="col-12 col-sm-12 col-md-6 col-lg-4 bs_country_selection">
          <label class="form-label">Country of Issue <span class="red">*</span></label>
          <div class="radio-check-box">
            <div class="check-radio-parent-box">
              <div class="form-check">
                <input class="form-check-input" type="radio" name="country_radio" id="india_radio"
                  value="India" v-model="formData.countryOfissue">
                <label class="form-check-label" for="india_radio">
                  India
                </label>
              </div>
            </div>
            <div class="check-radio-parent-box">
              <div class="form-check">
                <input class="form-check-input" type="radio" name="country_radio" id="other_radio"
                  value="Other" v-model="formData.countryOfissue">
                <label class="form-check-label" for="other_radio">
                  Other
                </label>
              </div>
            </div>
          </div
        </div> -->

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Date of Birth <span class="red">*</span></label>
          <!-- <input type="text" class="form-control" v-model="formData.dateOfBirth" placeholder="DD-MM-YYYY" readonly> -->
          <date-picker v-model:value="formData.dateOfBirth" type="date" format="DD-MM-YYYY" placeholder="DD-MM-YYYY"
            :editable="true" :clearable="true" :input-attr="{
              onkeydown: `return (
                (event.key >= '0' && event.key <= '9') || 
                event.key === '/' || 
                event.key === '-' || 
                event.key === 'Backspace' || 
                event.key === 'Tab' || 
                event.key === 'ArrowLeft' || 
                event.key === 'ArrowRight'
              )`
            }">
          <!-- <date-picker v-model:value="formData.dateOfBirth" type="date" format="DD-MM-YYYY" placeholder="DD-MM-YYYY"
            :editable="true" :clearable="true" :disabled="!isPassPortUploaded" :input-attr="{
              onkeydown: `return (
                (event.key >= '0' && event.key <= '9') || 
                event.key === '/' || 
                event.key === '-' || 
                event.key === 'Backspace' || 
                event.key === 'Tab' || 
                event.key === 'ArrowLeft' || 
                event.key === 'ArrowRight'
              )`
            }"> -->
          </date-picker>
        </div>

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Place of Issue <span class="red">*</span></label>
          <!-- <input type="text" class="form-control" v-model="formData.placeOfIssue" placeholder="Place of Issue"
            :disabled="!isPassPortUploaded"> -->
          <input type="text" class="form-control" v-model="formData.placeOfIssue" placeholder="Place of Issue">
        </div>

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Given Name <span class="red">*</span></label>
          <!-- <input type="text" class="form-control" v-model="formData.firstName" placeholder="Given Name"
            :disabled="!isPassPortUploaded" @input="validateName('firstName')" maxlength="50"> -->
          <input type="text" class="form-control" v-model="formData.firstName" placeholder="Given Name"
             @input="validateName('firstName')" maxlength="50">
        </div>

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Surname <span class="red">*</span></label>
          <!-- <input type="text" class="form-control" v-model="formData.lastName" placeholder="Surname"
            :disabled="!isPassPortUploaded" @input="validateName('lastName')" maxlength="50"> -->
          <input type="text" class="form-control" v-model="formData.lastName" placeholder="Surname"
             @input="validateName('lastName')" maxlength="50">
        </div>

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Passport Number</label> 
          <!-- <span class="red">*</span> -->
          <input type="text" class="form-control" v-model="formData.passportNo" placeholder="Passport Number" disabled>
        </div>

        <!-- <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Date of Issue</label>
          <input type="date" class="form-control" v-model="formData.dateOfIssue" placeholder="DD/MM/YYYY" :readonly="!isEditable" :max="today" />
        </div> -->

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Date of Issue <span class="red">*</span></label>
          <date-picker v-model:value="formData.dateOfIssue" type="date" format="DD-MM-YYYY" placeholder="DD-MM-YYYY"
            :editable="true" :clearable="true" :input-attr="{
              onkeydown: `return (
                (event.key >= '0' && event.key <= '9') || 
                event.key === '/' || 
                event.key === '-' || 
                event.key === 'Backspace' || 
                event.key === 'Tab' || 
                event.key === 'ArrowLeft' || 
                event.key === 'ArrowRight'
              )`
            }">
          <!-- <date-picker v-model:value="formData.dateOfIssue" type="date" format="DD-MM-YYYY" placeholder="DD-MM-YYYY"
            :editable="true" :clearable="true" :disabled="!isPassPortUploaded" :input-attr="{
              onkeydown: `return (
                (event.key >= '0' && event.key <= '9') || 
                event.key === '/' || 
                event.key === '-' || 
                event.key === 'Backspace' || 
                event.key === 'Tab' || 
                event.key === 'ArrowLeft' || 
                event.key === 'ArrowRight'
              )`
            }"> -->
          </date-picker>
        </div>

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Date of Expiry <span class="red">*</span></label>
          <date-picker v-model:value="formData.expiryDate" type="date" format="DD-MM-YYYY" placeholder="DD-MM-YYYY"
            :editable="true" :clearable="true" :disabled-date="chooseExpiryDate" :input-attr="{
              onkeydown: `return (
                (event.key >= '0' && event.key <= '9') || 
                event.key === '/' || 
                event.key === '-' || 
                event.key === 'Backspace' || 
                event.key === 'Tab' || 
                event.key === 'ArrowLeft' || 
                event.key === 'ArrowRight'
              )`
            }">
          <!-- <date-picker v-model:value="formData.expiryDate" type="date" format="DD-MM-YYYY" placeholder="DD-MM-YYYY"
            :editable="true" :clearable="true" :disabled="!isPassPortUploaded" :input-attr="{
              onkeydown: `return (
                (event.key >= '0' && event.key <= '9') || 
                event.key === '/' || 
                event.key === '-' || 
                event.key === 'Backspace' || 
                event.key === 'Tab' || 
                event.key === 'ArrowLeft' || 
                event.key === 'ArrowRight'
              )`
            }"> -->
          </date-picker>
        </div>

        <div class="col-12 col-sm-12 col-md-6 col-lg-4">
          <label class="form-label">Place of Birth <span class="red">*</span></label>
          <!-- <input type="text" class="form-control" v-model="formData.placeOfBirth" placeholder="Place of Birth"
            :disabled="!isPassPortUploaded"> -->
          <input type="text" class="form-control" v-model="formData.placeOfBirth" placeholder="Place of Birth">
        </div>

        <!-- Add this above or near the fields -->
        <!-- <div class="col-md-12 d-flex justify-content-center">
          <button :disabled="!isPassPortUploaded" @click="enableEdit"
            class="btn btn_primary_2 mt-4 m-auto btn_css">Edit</button>
        </div> -->

      </div>
    </div>
  </div>

  <div class="profile_detail_btns">
    <div>

    </div>
    <!-- <div class="d-flex justify-content-end">
      <button :disabled="!isPassPortUploaded" @click="updatePassport"
        class="btn btn_css btn_primary btn_medium ms-3">Next</button>
    </div> -->
    <!-- <div class="d-flex justify-content-end" v-if="isEditable">
      <button :disabled="!isPassPortUploaded" @click="updatePassport" class="btn btn_css btn_primary btn_medium ms-3">
        Save & Next
      </button>
    </div>

    <div class="d-flex justify-content-end" v-else>
      <button :disabled="!isPassPortUploaded" @click="updatePassport" class="btn btn_css btn_primary btn_medium ms-3">
        Next
      </button>
    </div> -->

    <div class="d-flex justify-content-end">
      <!-- <button :disabled="!isPassPortUploaded" @click="updatePassport" class="btn btn_css btn_primary btn_medium ms-3">
        Next -->
      <button  @click="updatePassport" class="btn btn_css btn_primary btn_medium ms-3">
        Next
      </button>
    </div>

  </div>

  <!--  Image Crop modal start here -->
  <div class="modal fade cropper_modal" id="cropperModal" tabindex="-1" aria-labelledby="cropperModalLabel"
    data-bs-backdrop="static" data-bs-keyboard="false" aria-hidden="true" ref="cropperModal">
    <div class="modal-dialog modal-dialog-centered modal-xl modal-dialog-scrollable">
      <div class="modal-content">
        <div class="modal-header">
          <h1 class="modal-title">Crop Passport Image</h1>
          <div class="d-flex justify-content-end">
            <button class="btn btn_css btn_medium btn_primary w-auto me-3" @click="getResult">Save</button>
            <!-- <button class="btn btn_css btn_medium btn_secondry_2 w-auto me-3" @click="clear">Clear</button> -->
            <button class="btn btn_css btn_medium btn_primary_2 w-auto me-3" @click="reset">Reset</button>
            <button class="btn btn_css btn_medium btn_primary_border w-auto" data-bs-dismiss="modal">Cancel</button>
          </div>
        </div>
        <div class="modal-body pb-3">
          <div class="cropper_box">
            <VuePictureCropper :boxStyle="{
              width: '100%',
              height: '100%',
              backgroundColor: '#f8f8f8',
              margin: 'auto',
            }" :img="pic" :options="{
              viewMode: 1,
              dragMode: 'crop',
            }" @ready="ready" />
          </div>
        </div>
      </div>
    </div>
  </div>
  <!--  Image Crop modal end here -->

  <!-- pop up -->
  <div class="modal fade" id="popupPassport" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" role="dialog"
    ref="popup">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <h1 class="modal-warning-title" v-if="modaltitle == 'Alert !' "><img src="../../../assets/img/alert-circle.svg">  {{modaltitle}}</h1>
          <h1 class="modal-title" v-else-if="modaltitle == 'Success' ">{{modaltitle}}</h1>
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

  <!-- pop up -->

</template>
<script>

import { defineComponent, ref, reactive, onMounted } from 'vue'
import VuePictureCropper, { cropper } from 'vue-picture-cropper'
// import { getLocales } from '../locales/live-demo'
import { Modal } from 'bootstrap'
import ProfileService from '../../../../src/services/ProfileService'
import DatePicker from 'vue-datepicker-next';
import dayjs from 'dayjs';




export default defineComponent({
  props: {
    userProfile: Object,
    profileLoaded: Boolean
  },

  components: {
    VuePictureCropper,
    DatePicker
  },
  emits: ['passport-data-update', 'passport-finished', 'passport-upload-status'],
  name: 'CandProfilePassport',




  setup(props, { emit }) {


    let popupmodal = null;
    const modaltitle = ref('');
    const modalmessage = ref('');



    onMounted(() => {
      proceedAfterExpiryWarning.value = false;
      if (window.bootstrap) {
        const popup = document.getElementById('popupPassport');
        if (popup) {
          popupmodal = new window.bootstrap.Modal(popup, {});
        }
      }

      fetchPassportData();
      fetchAllNationalities();
      fetchAllCountries();

      if (cropperModal.value) {
        cropperModal.value.addEventListener('hidden.bs.modal', () => {
          if (uploadInput.value) {
            uploadInput.value.value = '';  // Clear the file input when modal closes
          }
        });
      }

    })


    const expiredPassportDate = ref(false);
    const proceedAfterExpiryWarning = ref(false);

    const isEditable = ref(false)
    const today = new Date().toISOString().split('T')[0];

    const nationalities = ref([])
    const countries = ref([])

    const enableEdit = () => {
      isEditable.value = true;
    };

    const convertToYYYYMMDD = (ddmmyyyy) => {
      if (!ddmmyyyy) return '';
      const [dd, mm, yyyy] = ddmmyyyy.split('-');
      return `${yyyy}-${mm}-${dd}`;
    };

    const handleModalOk = () => {
      if (modaltitle.value === "Passport Expiry Warning") {
        proceedAfterExpiryWarning.value = true;
        popupmodal?.hide();
        updatePassportData();
      } else {
        popupmodal?.hide();
      }

      if (modaltitle.value === "Passport Expired" || modalmessage.value.includes("expired")) {
        popupmodal?.hide();

        setTimeout(() => {
          modaltitle.value = "Success";
          modalmessage.value = "Passport details updated successfully.";
          popupmodal?.show();
        }, 300);
        return;
      }

      popupmodal.hide();

      // Only go to next tab if update was successful
      if (modaltitle.value === "Success" && modalmessage.value.includes("updated")) {
        setTimeout(() => {
          const careerTab = document.getElementById('career_details_pills_tab');
          if (careerTab) {
            careerTab.click();
          }
        }, 200);
      }
    };



    const locales = {
      tips: 'Select an image to crop',
      selectPictureButtonText: 'Select Picture',
      previewTips: {
        dataURL: 'Preview (Base64):',
        blob: 'Preview (Blob URL):',
        print: 'You can print or use the image below.',
      },
      fileName: 'cropped-image.jpg',
    }
    const originalFileName = ref('')
    const pic = ref('')
    const result = ref({
      dataURL: '',
      blobURL: '',
    })
    var passportData = reactive({
      dataURL: '',
      blobURL: '',
      filename: '',
      id: null
    });
    const formData = ref({
      dateOfBirth: '',
      placeOfIssue: '',
      firstName: '',
      lastName: '',
      passportNo: '',
      dateOfIssue: null,
      expiryDate: '',
      placeOfBirth: '',
      id: null,
      countryOfissue: '',
      nationality: ''
    });

    const uploadInput = ref(null)
    const cropperModal = ref(null)
    const croppedFile = ref(null)
    const userDetails = ref(JSON.parse(localStorage.getItem('user') || '{}'));
    const loading = ref(false)
    const loader = ref('dots')
    const countryOfissue = ref('')
    const nationality = ref('')
    const isPassPortUploaded = ref(false)
    const proceedAfterExpiredPassportWarning = ref(false);

    let modalInstance = null

    // Trigger hidden file input click
    const triggerFileSelect = () => {
      if (uploadInput.value) {
        uploadInput.value.click()
      }
    }

    // On file selected, read it & open modal
    const selectFile = (e) => {
      const allowedExtensions = ['jpg', 'jpeg', 'png'];
      const file = e.target.files[0];
      if (!file) return;

      const ext = file.name.split('.').pop().toLowerCase();
      if (!allowedExtensions.includes(ext)) {
        modaltitle.value = 'Alert !'
        modalmessage.value = 'Invalid File. Only JPG,JPEG,PNG allowed.';
        popupmodal.show();
        return;
      }

      // Check file size - 5MB in bytes
      const maxSize = 5 * 1024 * 1024 // 5MB
      if (file.size > maxSize) {
        modaltitle.value = 'Alert !'
        modalmessage.value = 'File Too Large. Please upload an image less than 5MB in size';
        popupmodal.show();
        if (uploadInput.value) {
          uploadInput.value.value = ''
        }
        return
      }

      originalFileName.value = file.name

      const reader = new FileReader()
      reader.readAsDataURL(file)
      reader.onload = () => {
        pic.value = String(reader.result)

        // Show modal
        if (cropperModal.value) {
          modalInstance = new Modal(cropperModal.value)
          modalInstance.show()

        }

        // Clear file input for next use
        if (uploadInput.value) {
          uploadInput.value.value = ''
        }
      }
    }

    const getResult = async () => {
      if (!cropper) return
      const base64 = cropper.getDataURL()
      const blob = await cropper.getBlob()
      if (!blob) return

      // const file = await cropper.getFile({
      //   fileName: originalName
      // })
      // Create a File object from the blob
      const file = new File([blob], originalFileName.value, {
        type: 'image/jpeg',
        lastModified: new Date().getTime()
      })

      console.log({ base64, blob, file })
      result.value.dataURL = base64
      result.value.blobURL = URL.createObjectURL(blob)
      croppedFile.value = file

      modalInstance?.hide()
      handleSave();
    }

    const handleSave = async () => {
      if (!croppedFile.value) {
        loading.value = false; // Stop loader

        modaltitle.value = 'Alert !'
        modalmessage.value = 'Please crop an image first';
        popupmodal.show();
        return;
      }

      loading.value = true; // Start loader

      try {
        await uploadPassport(
          croppedFile.value,
          result.value.dataURL,
          result.value.blobURL
        );
      } finally {
        loading.value = false; // Stop loader
      }
    };

    const uploadPassport = async (file, dataURL, blobURL) => {
      var allowedExtensions = ['jpg', 'jpeg', 'png']
      var fileExtension = file.name.split('.').pop().toLowerCase()
      if (!allowedExtensions.includes(fileExtension)) {
        modaltitle.value = 'Alert !'
        modalmessage.value = 'Invalid File Type. Please upload a valid image file (jpg, jpeg, png )';
        return
      }

      var path = file.name;
      path = path.replace(/\\/g, "\\\\");
      var n = path.lastIndexOf("/");
      var res = path.substring(n + 1);
      var v = res.lastIndexOf("\\");
      var f = res.substring(v + 1);

      passportData.dataURL = dataURL;
      passportData.blobURL = blobURL;
      passportData.filename = f;

      var formData1 = new FormData();
      // Replace the complex path manipulation with a simpler approach
      const fileName = file.name.split('\\').pop().split('/').pop();
      formData1.append("file", file, fileName);
      try {
        const response = await ProfileService.uploadPassportToServer(formData1);
        const returnData = response.data;

        // Handle successful upload
        const filedetailsforPassport = returnData;
        const fileUrl = filedetailsforPassport.fileURL;

        // Update passport data
        const userPassport = {
          name: fileUrl.split('/')[5],
          countryOfissue: countryOfissue.value,
          path: fileUrl
        };

        // Check if India radio is selected
        // const indiaRadioSelected = document.querySelector('#india_radio').checked;

        // if (indiaRadioSelected) {
        // Call OCR function
        await readOcr(userPassport);
        // }

        console.log('Upload response:', returnData);
      } catch (error) {
        // Handle errors
        let errorMessage = 'File Upload failed';
        if (error.message === 'invalid file format') {
          errorMessage = 'Invalid file extension';
        }

        modaltitle.value = 'Alert !'
        modalmessage.value = errorMessage;
        popupmodal.show();

      } finally {
        // Hide loader
        loading.value = false;
      }
    };
    const readOcr = async (incomingData) => {
      try {
        incomingData.id = userDetails.value?.id;
        incomingData.filename = passportData.filename;

        const response = await ProfileService.readOcr(incomingData);
        const ocrData = response.data;

        if (ocrData) {
          const isUniquePassport = ocrData.isUniquePassport;

          if (!isUniquePassport) {
            loading.value = false; // Stop loader before showing error
            modaltitle.value = 'Alert !'
            modalmessage.value = 'Duplicate passport found. Please upload a different passport image.';
            popupmodal.show();

            result.value.dataURL = '';
            result.value.blobURL = '';
            uploadInput.value.value = ''; // Clear the file input
            return;
          }

          loading.value = false;
          modaltitle.value = "Success";
          modalmessage.value = 'Passport details extracted successfully';
          popupmodal.show();

          // Then validate expiry and show warning if needed
          // if (ocrData.expiryDate) {
          //   const [dd, mm, yyyy] = ocrData.expiryDate.split('-');
          //   const expiry = new Date(`${mm}/${dd}/${yyyy}`);
          //   const today = new Date();

          //   // Calculate the difference in months
          //   const monthsDiff = (expiry.getFullYear() - today.getFullYear()) * 12 +
          //     (expiry.getMonth() - today.getMonth());

          //   if (monthsDiff <= 12) {
          //     loading.value = false; // Ensure loader is stopped before showing warning
          //     modaltitle.value = "Passport Expiry Warning";
          //     modalmessage.value = `Your passport expires within 12 months (on ${ocrData.expiryDate}).<br><br>
          //       Please check the passport expiry and consider renewing your passport.<br><br>
          //       You may proceed with your application, but ensure your passport is valid.`;
          //     popupmodal.show();

          //     // await Swal.fire({
          //     //   icon: 'warning',
          //     //   title: 'Passport Expiry Warning',
          //     //   html: `Your passport expires within 12 months (on ${ocrData.expiryDate}).<br><br>
          //     //     Please check the passport expiry and consider renewing your passport.<br><br>
          //     //     You may proceed with your application, but ensure your passport is valid.`,
          //     //   confirmButtonText: 'I Understand'
          //     // });
          //   }
          // }

          formData.value = {
            dateOfBirth: ocrData.dateOfBirth || '',
            placeOfIssue: ocrData.placeOfIssue || '',
            firstName: ocrData.firstName || '',
            lastName: ocrData.lastName || '',
            passportNo: ocrData.passportNo || '',
            dateOfIssue: ocrData.dateOfIssue || '',
            expiryDate: ocrData.expiryDate || '',
            placeOfBirth: ocrData.placeOfBirth || '',
            id: userDetails.value?.id || null,
            path: incomingData.path || '',
            countryOfissue: ocrData.countryOfissue || '',
            nationality: ocrData.nationality || '',
            // countryOfissue: countryOfissue.value || 'India',
          };

          if (!ocrData.passportNo || ocrData.passportNo.trim() === '') {
            loading.value = false; // Stop loader before showing error
            modaltitle.value = 'Alert !'
            modalmessage.value = 'Passport number not found in the image. Please upload a clear image';
            popupmodal.show();

            result.value.dataURL = '';
            result.value.blobURL = '';
            uploadInput.value.value = ''; // Clear the file input
            return;
          }

          if (formData.value.dateOfBirth) {
            const dob = dayjs(formData.value.dateOfBirth, 'DD-MM-YYYY');
            const today = dayjs();
            const age = today.diff(dob, 'year'); // Calculate age in years

            if (age < 18) {
              loading.value = false; 
              modaltitle.value = 'warning !'
              modalmessage.value = 'According to date of birth you are below 18 years.';
              popupmodal.show();
            }
          }
          fetchPassportData();
        } else {
          loading.value = false; // Stop loader before showing error
          modaltitle.value = 'Alert !'
          modalmessage.value = 'Your passport image is not clear. Please upload a clear image';
          popupmodal.show();

          result.value.dataURL = '';
          result.value.blobURL = '';
          uploadInput.value.value = ''; // Clear the file input
        }
      } catch (error) {
        console.error('OCR Error:', error);
        modaltitle.value = 'Alert !'
        modalmessage.value = 'Failed to process passport image';
        popupmodal.show();

        result.value.dataURL = '';
        result.value.blobURL = '';
        uploadInput.value.value = ''; // Clear the file input
      }
    };


    // Add this date formatting function near the top of your setup function

    const fetchPassportData = async () => {
      try {
        const id = userDetails.value?.id;
        if (!id) return;

        const response = await ProfileService.fetchPassportdata(id);
        const data = response.data;

        if (data) {
          isPassPortUploaded.value = true;
          // Clear any temporary cropped image result
          result.value = {
            dataURL: '',
            blobURL: ''
          };

          formData.value = {
            dateOfBirth: data.dateOfBirth || '',
            placeOfIssue: data.placeOfIssue || '',
            firstName: data.firstName || '',
            lastName: data.lastName || '',
            passportNo: data.passportNo || '',
            dateOfIssue: data.dateOfIssue || '',
            // dateOfIssue: convertToYYYYMMDD(data.dateOfIssue || ''),
            expiryDate: data.expiryDate || '',
            placeOfBirth: data.placeOfBirth || '',
            id: data.id || id,
            path: data.path || '', // S3 file URL
            countryOfissue: data.countryOfissue || '',
            nationality: data.nationality || '',
            isPassportComplete: data.isPassportComplete || false,
          };

          if (formData.value.dateOfIssue) {
            formData.value.dateOfIssue = dayjs(formData.value.dateOfIssue, 'DD-MM-YYYY').toDate();
          }

          if (formData.value.expiryDate) {
            formData.value.expiryDate = dayjs(formData.value.expiryDate, 'DD-MM-YYYY').toDate();
          }

          if (formData.value.dateOfBirth) {
            formData.value.dateOfBirth = dayjs(formData.value.dateOfBirth, 'DD-MM-YYYY').toDate();
          }
        }

        // emit('passport-upload-status', isPassPortUploaded.value);
        emit('passport-upload-status', formData.value.isPassportComplete);
        emit('passport-data-update', formData.value);

      } catch (error) {
        console.error('Error fetching passport data:', error);
      }
    };

    const fetchPassportStatus = async () => {
      try {
        const id = userDetails.value?.id;
        if (!id) return false;

        const response = await ProfileService.fetchPassportdata(id);
        const data = response.data;
        removeModalBackdrop();
      //  popupmodal.hide();
        return data?.isPassportComplete === true;
      } catch (error) {
        console.error('Error fetching passport data:', error);
        return false;
      }
    };

const removeModalBackdrop = () => {
  // Remove all .modal-backdrop elements
  document.querySelectorAll('.modal-backdrop').forEach(el => el.remove());
  // Remove 'modal-open' class from body if present
  document.body.classList.remove('modal-open');
};

    const unlockAllProfileTabs = async () => {
      emit('passport-finished')
    }


    const clear = () => cropper?.clear()
    const reset = () => cropper?.reset()
    const ready = () => {
      console.log('Cropper is ready.')

      // Force cropper to resize after a slight delay
      setTimeout(() => {
        cropper?.resize();
        cropper?.reset()
      }, 200)

    }
    const updatePassport = async () => {
       
        const success = await updatePassportData();

      if (!success) {
        console.warn("Passport update failed. Not moving to next page.");
        return;
      }

      const passportCompleteStatus = await fetchPassportStatus();
      // if (passportCompleteStatus) {
      //   unlockAllProfileTabs();
      // }
      
      // Close modal if it's open before proceeding
      // if (popupmodal && popupmodal._isShown) {
      //   popupmodal.hide();
      //   await new Promise(resolve => setTimeout(resolve, 200));
      // }
      // Use setTimeout to ensure DOM is updated
      // setTimeout(() => {
      //   const careerTab = document.getElementById('career_details_pills_tab');
      //   if (careerTab) {
      //     careerTab.click();
      //   } else {
      //     console.warn('Career details tab not found');
      //   }
      // }, 100);
    };



    const updatePassportData = async () => {
      loading.value = true;
      const userId = userDetails.value?.id || null;
      const updatedFormData = {
        ...formData.value,
        userid: userId,
      };

      console.log('Updating passport data with:', updatedFormData);

  // --- Validation checks ---
  if (
    !updatedFormData.dateOfBirth ||
    !updatedFormData.dateOfIssue ||
    !updatedFormData.expiryDate ||
    !updatedFormData.firstName?.trim() ||
    !updatedFormData.lastName?.trim() ||
    // !updatedFormData.passportNo?.trim() ||
    !updatedFormData.placeOfBirth?.trim() ||
    !updatedFormData.placeOfIssue?.trim() ||
    !updatedFormData.countryOfissue?.trim() ||
    !updatedFormData.nationality?.trim()
  ) {
    loading.value = false;
    modaltitle.value = 'Alert !'
    modalmessage.value = 'Please fill all mandatory fields before submitting.';
    popupmodal.show();
    
    return false; 
  }

  // DOB validation
  if (!dayjs(updatedFormData.dateOfBirth).isBefore(dayjs())) {
    modaltitle.value = 'Alert !'
    modalmessage.value = 'Invalid DOB. Date of Birth must be in the past.';
    popupmodal.show();
    loading.value = false;
    return false; 
  }

  // Date of issue validation
  if (!dayjs(updatedFormData.dateOfIssue).isBefore(dayjs())) {
    modalmessage.value = 'Invalid Date of Issue. Date of Issue cannot be in the future.';
    modaltitle.value = 'Alert !'
    popupmodal.show();
    loading.value = false;
    return false; 
  }
  if (dayjs(updatedFormData.dateOfIssue).isBefore(dayjs(updatedFormData.dateOfBirth))) {
    modaltitle.value = "Warning";
    modalmessage.value = 'Invalid Date of Issue. Date of Issue must be after Date of Birth.';
    popupmodal.show();
    loading.value = false;
    return false; 
  }

      // Expiry date validation
      if (dayjs(updatedFormData.expiryDate).isBefore(dayjs())) {
        // modaltitle.value = "Warning";
        // modalmessage.value = 'Invalid Expiry Date. Passport is already expired.';
        // popupmodal.show();
        // loading.value = false;
        expiredPassportDate.value=true;
      }
      if (dayjs(updatedFormData.expiryDate).isBefore(dayjs(updatedFormData.dateOfIssue))) {
        modaltitle.value = "Warning";
        modalmessage.value = 'Invalid Expiry Date. Expiry date must be after Date of Issue.';
        popupmodal.show();
        loading.value = false;
        return false;
      }

      // Format dates before sending
      updatedFormData.dateOfBirth = dayjs(updatedFormData.dateOfBirth).format('DD-MM-YYYY');
      updatedFormData.dateOfIssue = dayjs(updatedFormData.dateOfIssue).format('DD-MM-YYYY');
      updatedFormData.expiryDate = dayjs(updatedFormData.expiryDate).format('DD-MM-YYYY');

      if (updatedFormData.expiryDate) {
        const [dd, mm, yyyy] = updatedFormData.expiryDate.split('-');
        const expiry = new Date(`${mm}/${dd}/${yyyy}`);
        const today = new Date();

        // Calculate the difference in months
        const monthsDiff = (expiry.getFullYear() - today.getFullYear()) * 12 +
          (expiry.getMonth() - today.getMonth());

        if (!expiredPassportDate.value && monthsDiff <= 12 && !proceedAfterExpiryWarning.value) {
          loading.value = false; // Ensure loader is stopped before showing warning
          modaltitle.value = "Passport Expiry Warning";
          modalmessage.value = `Your passport expires within 12 months (on ${updatedFormData.expiryDate}).<br><br>
                Please check the passport expiry and consider renewing your passport.<br><br>
                You may proceed with your application, but ensure your passport is valid.`;
          popupmodal?.show();
          return;
          // await Swal.fire({
          //   icon: 'warning',
          //   title: 'Passport Expiry Warning',
          //   html: `Your passport expires within 12 months (on ${updatedFormData.expiryDate}).<br><br>
          //     Please check the passport expiry and consider renewing your passport.<br><br>
          //     You may proceed with your application, but ensure your passport is valid.`,
          // });
        }
      }

      updatedFormData.firstName = updatedFormData.firstName?.trim() || "";
      updatedFormData.lastName = updatedFormData.lastName?.trim() || "";

      try {
        const response = await ProfileService.updatePassportData(updatedFormData);

        if (response.status === 200 && response.data == 'success' && !expiredPassportDate.value) {
          isEditable.value = false;
          proceedAfterExpiryWarning.value = false;
          emit('passport-data-update', updatedFormData);
          modaltitle.value = "Success";
          modalmessage.value = 'Passport details updated successfully';
          popupmodal?.show();

          await fetchPassportData();
          return true;
        } else if(response.status === 200 && response.data == 'success' && expiredPassportDate.value){
          isEditable.value = false;
            expiredPassportDate.value=false;
          emit('passport-data-update', updatedFormData);
          modaltitle.value = "Warning";
          modalmessage.value = 'Your passport has expired. The provided passport is no longer valid.';
          popupmodal?.show();

          await fetchPassportData();
          return true;

        }
        else {
          modaltitle.value = 'Alert !'
          modalmessage.value = 'Failed to update passport details';
          popupmodal.show();

          await fetchPassportData();
          return false;
        }
      } catch (error) {
        console.error('Error updating passport data:', error);
        modaltitle.value = 'Alert !'
        modalmessage.value = 'An error occurred while updating passport details';
        popupmodal.show();

        await fetchPassportData();
        return false;
      } finally {
        loading.value = false;
      }
    };

    const fetchAllNationalities = async () => {
      try {
        ProfileService.fetchAllNationalities()
          .then((response) => {
            console.log('Nationalities fetched:', response.data);
            nationalities.value = response.data;
          })
      } catch (error) {
        console.error('Error fetching nationalities:', error);
      }
    };

    const fetchAllCountries = async () => {
      try {
        ProfileService.fetchCountries()
          .then((response) => {
            console.log('countries fetched:', response.data);
            countries.value = response.data;
          })
      } catch (error) {
        console.error('Error fetching countries:', error);
      }
    };

    // const validateName = (field) => {
    //   formData.value[field] = formData.value[field].replace(/[^A-Za-z\s'-]/g, '');
    // };
    const validateName = (field) => {
      formData.value[field] = formData.value[field].replace(/[@0-9]/g, '');
    };
    return {
      locales,
      pic,
      result,
      uploadInput,
      cropperModal,
      triggerFileSelect,
      selectFile,
      getResult,
      clear,
      reset,
      ready,
      handleSave,
      formData,
      loading,
      loader,
      isPassPortUploaded,
      isEditable,
      enableEdit,
      updatePassportData,
      today,
      updatePassport,
      fetchPassportData,
      unlockAllProfileTabs,
      fetchAllNationalities,
      nationalities,
      countries,
      validateName,
      handleModalOk,

      modaltitle,
      modalmessage,
    }

  },
  methods: {
    chooseExpiryDate(d) {
      const issue = this.formData.dateOfIssue;
      if (!issue) {
        return false;
      }
      const issueDate = new Date(issue);
      issueDate.setHours(0, 0, 0, 0);
      return d <= issueDate;
    }
  },
})
</script>







