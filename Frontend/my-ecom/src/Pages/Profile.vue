<template>
  <div class="flex justify-center items-center min-h-screen bg-gray-50">
    <div class="bg-white shadow-lg rounded-2xl p-8 w-full max-w-md">
      <h2 class="text-2xl font-bold text-center text-gray-800 mb-6">
        My Profile
      </h2>

      <div v-if="isLoading" class="text-center text-gray-500">Loading...</div>

      <div v-else>
        <div class="mb-4">
          <label class="block text-gray-600 font-medium mb-1">Username</label>
          <input
            type="text"
            :value="user.username"
            readonly
            class="w-full p-3 border border-gray-300 rounded-lg bg-gray-100"
          />
        </div>

        <div class="mb-4">
          <label class="block text-gray-600 font-medium mb-1">Email</label>
          <input
            type="email"
            :value="user.email"
            readonly
            class="w-full p-3 border border-gray-300 rounded-lg bg-gray-100"
          />
        </div>

        <button
          @click="logout"
          class="w-full bg-red-500 hover:bg-red-600 text-white font-semibold py-2 px-4 rounded-lg transition"
        >
          Logout
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getUserProfile } from "../services/userService";

const user = ref({ username: "", email: "" });
const isLoading = ref(true);

onMounted(async () => {
  try {
    const data = await getUserProfile();
    user.value = data;
  } catch (error) {
    console.error("Error fetching user:", error);
  } finally {
    isLoading.value = false;
  }
});

const logout = () => {
  localStorage.removeItem("token");
  localStorage.removeItem("userId");
  window.location.href = "/login";
};
</script>

<style scoped>
body {
  font-family: 'Inter', sans-serif;
}
</style>
