import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useUserStore = defineStore('user', () => {

    const userInfo = ref();

    function setUserInfo(user){
        userInfo.value = user;
    }

    return {
        userInfo,
        setUserInfo
    }

})
