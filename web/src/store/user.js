import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const userStore = defineStore('user', () => {

    const currentUser = ref();

    return {
        currentUser
    }

})
