import {createRouter, createWebHistory} from 'vue-router'
import AdminLayout from "@/views/layout/AdminLayout.vue";
import FrontLayout from "@/views/layout/FrontLayout.vue";

const router = createRouter({
    history: createWebHistory(),
    routes: getRoutes()
})

function getRoutes() {
    let defaultRoutes = [
        {
            path: '/',  //  浏览器地址栏里的 URL 路径
            name: 'front',  //  路由的全局 唯一 标识，用于跳转，如 router.push({ name:'xxx' })
            component: FrontLayout, //  当前路径要渲染的 Vue 组件，不是最终页面
            redirect: '/index', //  路径重定向规则（ path 本身不是页面，所以需要一个默认 child 页面）
            //  嵌套路由（子路由）
            children: [
                //  子路由继承 父路径、父组件，并在父组件的 <router-view /> 中渲染
                //  最终页面 = 父路由的 component + 当前子路由的 component
                {
                    path: 'index',
                    name: 'front-index',
                    //  懒加载，访问时才 import
                    component: () =>
                        import('../views/front/Index.vue')
                },
                {
                    path: 'productDetails/:id',
                    name: 'front-productDetails',
                    component: () => import('../views/front/ProductDetails.vue')
                },
                {
                    path: 'personalCenter',
                    name: 'front-personalCenter',
                    component: () => import('../views/front/PersonalCenter.vue')
                },
                {
                    path: 'productList',
                    name: 'front-productList',
                    component: () => import('../views/front/ProductList.vue')
                },
                {
                    path: 'shoppingCart',
                    name: 'front-shoppingCart',
                    component: () => import('../views/front/ShoppingCart.vue')
                },
                {
                    path: 'productOrder',
                    name: 'front-ProductOrder',
                    component: () => import('../views/front/ProductOrder.vue')
                },
                {
                    path: 'editCurrentUser',
                    name: 'user-editCurrentUser',
                    component: () =>
                        import ('../views/EditCurrentUser.vue')
                },
                {
                    path: 'editPassword',
                    name: 'user-editPassword',
                    component: () =>
                        import ('../views/EditPassword.vue')
                },
                {
                    path: "balanceInfo",
                    name: "user-balanceInfo",
                    component: () =>
                        import ('../views/BalanceInfo.vue')
                },

            ]
        },
        {
            path: '/admin',
            name: 'admin',
            component: AdminLayout,
            redirect: "/admin/home",
            children: [
                {
                path: "home",
                name: "admin-home",
                component: () =>
                    import ('../views/admin/Home.vue')
                },
                {
                    path: 'editCurrentUser',
                    name: 'admin-editCurrentUser',
                    component: () =>
                        import ('../views/EditCurrentUser.vue')
                },
                {
                    path: 'editPassword',
                    name: 'admin-editPassword',
                    component: () =>
                        import ('../views/EditPassword.vue')
                },
                {
                    path: 'admin',
                    name: 'admin-admin',
                    component: () =>
                        import ('../views/admin/AdminManage.vue')
                },
                {
                    path: 'user',
                    name: 'admin-user',
                    component: () =>
                        import('../views/admin/UserManage.vue')
                },
                {
                    path: 'shop',
                    name: 'admin-shop',
                    component: () =>
                        import('../views/admin/ShopManage.vue')
                },
                {
                    path: 'productType',
                    name: 'admin-productType',
                    component: () =>
                        import('../views/admin/ProductTypeManage.vue')
                },
                {
                    path: 'productCollect',
                    name: 'admin-productCollect',
                    component: () =>
                        import('../views/admin/productCollectManage.vue')
                },
                {
                    path: 'productBrowsingHistory',
                    name: 'admin-productBrowsingHistory',
                    component: () =>
                        import ('../views/admin/ProductBrowsingHistoryManage.vue')
                },
                {
                    path: 'product',
                    name: 'admin-product',
                    component: () =>
                        import ('../views/admin/ProductManage.vue')
                },
                {
                    path: 'shippingAddress',
                    name: 'admin-shippingAddress',
                    component: () =>
                        import ('../views/admin/ShippingAddressManage.vue')
                },
                {
                    path: 'productOrder',
                    name: 'admin-productOrder',
                    component: () =>
                        import ('../views/admin/ProductOrderManage.vue')
                },
                {
                    path: 'productOrderEvaluate',
                    name: 'admin-productOrderEvaluate',
                    component: () =>
                        import ('../views/admin/ProductOrderEvaluateManage.vue')
                },
                {
                    path: 'shopCollect',
                    name: 'admin-shopCollect',
                    component: () =>
                        import ('../views/admin/ShopCollectManage.vue')
                },
                {
                    path: 'advertising',
                    name: 'admin-advertising',
                    component: () =>
                        import ('../views/admin/AdvertisingManager.vue')
                },
                {
                    path: 'slideshow',
                    name: 'admin-slideshow',
                    component: () =>
                        import ('../views/admin/SlideshowManage.vue')
                }
            ]
        },
        {
            path: "/login",
            name: "login",
            component: () =>
                import ('../views/Login.vue')
        },
        {
            path: "/register",
            name: "register",
            component: () =>
                import ('../views/Register.vue')
        },
        {
            path: "/retrievePassword",
            name: "front-retrievePassword",
            component: () =>
                import ('../views/RetrievePassword.vue')
        }
        ];
    defaultRoutes.push({
        path: '/:pathMatch(.*)*',
        name: 'NotFound',
        meta: {
            name: ''
        },
        component: () => import ('../views/404.vue')
    })
    console.log('getDynamicRoutes', defaultRoutes)
    return defaultRoutes;
}

router.beforeEach((to, from, next) => {
    next();
});
export default router
