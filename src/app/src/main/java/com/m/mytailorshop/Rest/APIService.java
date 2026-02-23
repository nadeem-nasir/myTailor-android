package com.m.mytailorshop.Rest;


import com.google.gson.JsonObject;
import com.m.mytailorshop.Customer.CustomerNameListModel;
import com.m.mytailorshop.Customer.NewCustomerMod;
import com.m.mytailorshop.Home.AdminModel;
import com.m.mytailorshop.Home.UserInfoModel;
import com.m.mytailorshop.Login.ForgotPassword;
import com.m.mytailorshop.Login.LoginModel;
import com.m.mytailorshop.Measurment.MeasurementModel;
import com.m.mytailorshop.Measurment.NewMeasurementModel;
import com.m.mytailorshop.Order.MainProductMain;
import com.m.mytailorshop.Order.OrderListNameModel;
import com.m.mytailorshop.Order.ProductMeasurement;
import com.m.mytailorshop.Order.TailorOrderCreateViewModel;
import com.m.mytailorshop.Product.MainMeasuremntType;
import com.m.mytailorshop.Product.MeasuremntInterfaceModel;
import com.m.mytailorshop.Product.ProductListMod;
import com.m.mytailorshop.Product.Products;
import com.m.mytailorshop.Profile.ProfileModel;
import com.m.mytailorshop.SignUp.CountryListMod;
import com.m.mytailorshop.SignUp.TokenMod;
import com.m.mytailorshop.SignUp.UserSignUpMod;
import com.m.mytailorshop.User.UserProfileModel;
import com.m.mytailorshop.User.UserSearchModel;
import com.m.mytailorshop.Worker.NewWorkerModel;
import com.m.mytailorshop.Worker.UpdateWorkerModel;
import com.m.mytailorshop.Worker.WorkerNameModel;
import com.m.mytailorshop.firebase.UserDeviceIdModel;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface APIService {


    @POST("api/Account/register")
    Call<UserSignUpMod> userRegisteration(@Body UserSignUpMod responseBody);

    @GET("api/Country/{pageNumber}/{rowsPerPage}")
    Call<CountryListMod> getCountryList(@Path("pageNumber") int pageNumber, @Path("rowsPerPage") int rowsPerPage);

    @FormUrlEncoded
    @POST("connect/token")
    Call<TokenMod> getToken(@Field("username") String username, @Field("password") String password,
                            @Field("scope") String scope, @Field("grant_type") String grant_type,
                            @Field("client_id") String client_id);

    @FormUrlEncoded
    @POST("connect/token")
    Call<TokenMod> refreshToken(
            @Field("scope") String scope,
            @Field("grant_type") String grant_type,
            @Field("client_id") String client_id,
            @Field("refresh_token") String refresh_token
    );

    @POST("api/Account/login")
    Call<LoginModel> login(@Body LoginModel loginModel);

    @POST("api/Account/ForgotPassword")
    Call<ResponseBody> forgetPassword(@Body ForgotPassword forgotPassword);

    //all operations on  my products
    @GET("api/Product/{pageNumber}/{rowsPerPage}")
    Call<ProductListMod> proList(@Path("pageNumber") int pageNumber, @Path("rowsPerPage") int rowsPerPage);

    @GET("api/Product/{pageNumber}/{rowsPerPage}/{searchCondition}")
    Call<ProductListMod> searchItems(@Path("pageNumber") int pageNumber, @Path("rowsPerPage")
            int rowsPerPage, @Path("searchCondition") String searchCondition);

    @GET("api/ProductMeasurement/{productId}")
    Call<MainMeasuremntType> measurementType(@Path("productId") int productId);

    @POST("api/ProductMeasurement")
    Call<ResponseBody> measurementTypes(@Body List<MeasuremntInterfaceModel> measurementTypeModel);

    @POST("api/Product")
    Call<Products> newProduct(@Body Products products);

    @DELETE("api/Product/{id}")
    Call<Void> deletedProduct(@Path("id") int id);

    @PUT("api/Product")
    Call<Void> updateProduct(@Body Products products);

    //measurement all operations
    @GET("api/MeasurementType/{pageNumber}/{rowsPerPage}")
    Call<MeasurementModel> namesOfMeasurement(@Path("pageNumber") int pageNumber, @Path("rowsPerPage") int rowsPerPage);

    @GET("api/MeasurementType/{pageNumber}/{rowsPerPage}/{searchCondition}")
    Call<MeasurementModel> searchOfMeasurement(@Path("pageNumber") int pageNumber,
                                               @Path("rowsPerPage") int rowsPerPage,
                                               @Path("searchCondition") String searchCondition);

    //updating measurement values
    @PUT("api/TailorOrder/OrderMeasurement/{orderId}")
    Call<Void> updateMeasurement(@Path("orderId") int orderId, @Body List<ProductMeasurement> update);

    //all operations on customer
    @GET("api/TailorCustomer/{pageNumber}/{rowsPerPage}")
    Call<CustomerNameListModel> customerNameList(@Path("pageNumber") int pageNumber, @Path("rowsPerPage") int rowsPerPage);

    @GET("api/TailorCustomer/{pageNumber}/{rowsPerPage}/{searchCondition}")
    Call<CustomerNameListModel> searchCustomerNameList(@Path("pageNumber") int pageNumber, @Path("rowsPerPage") int rowsPerPage, @Path("searchCondition") String searchCondition);

    //all operations on worker
    @GET("api/TailorWorker")
    Call<WorkerNameModel[]> workerList();

    //create order
    @GET("api/ProductMeasurement/{customerId}/{productId}")
    Call<MainProductMain> measurementType(@Path("customerId") int customerId,
                                          @Path("productId") int productId);

    @POST("api/TailorOrder/{customerId}")
    Call<ResponseBody> saveOrder(@Body TailorOrderCreateViewModel tailorOrderCreateViewModel,
                                 @Path("customerId") int customerId);

    //name of placed order
    @GET("api/TailorOrder/{pageNumber}/{rowsPerPage}")
    Call<OrderListNameModel> ordersName(@Path("pageNumber") int pageNumber,
                                        @Path("rowsPerPage") int rowsPerPage);


    @GET("api/TailorOrder/{pageNumber}/{rowsPerPage}/{searchCondition}")
    Call<OrderListNameModel> ordersNameSearch(@Path("pageNumber") int pageNumber,
                                              @Path("rowsPerPage") int rowsPerPage, @Path("searchCondition") String searchCondition);

    //close and complete operation  on order
    @PUT("api/TailorOrder/OrderStatus/{orderId}/{orderStatusId}")
    Call<Void> closeOrder(@Path("orderId") int orderId, @Path("orderStatusId") int orderStatusId);

    // delete order
    @DELETE("api/TailorOrder/{id}")
    Call<Void> deleteOrder(@Path("id") int id);

    //updating profile
    @PUT("api/Tailor")
    Call<Void> updateProfile(@Body ProfileModel profileModel);

    @GET("api/Tailor")
    Call<ProfileModel> profileInfo();

    //adding new customer
    @POST("api/TailorCustomer")
    Call<NewCustomerMod> newCustomer(@Body NewCustomerMod newCustomer);

    //updating customer
    @PUT("api/TailorCustomer")
    Call<Void> updateCustomer(@Body NewCustomerMod newCustomer);

    //customer delete
    @DELETE("api/TailorCustomer/{id}")
    Call<Void> deleteCustomer(@Path("id") int id);

    //update measurement
    @PUT("api/MeasurementType")
    Call<Void> updateMeasurement(@Body NewMeasurementModel newMeasurementModel);

    //adding new measurement
    @POST("api/MeasurementType")
    Call<NewMeasurementModel> createMeasurement(@Body NewMeasurementModel newMeasurementModel);

    //delete measurement
    @DELETE("api/MeasurementType/{id}")
    Call<Void> deleteMeasurement(@Path("id") int id);

    //new worker
    @POST("api/TailorWorker")
    Call<NewWorkerModel> newWorker(@Body NewWorkerModel moddel);

    //update worker
    @PUT("api/TailorWorker")
    Call<Void> updateWorker(@Body UpdateWorkerModel moddel);

    //delete worker
    @DELETE("api/TailorWorker/{id}")
    Call<Void> deleteWorker(@Path("id") int id);

    //all orders e.g pending delieverd,completed with search
    @GET("api/TailorOrder/OrderStatus/{orderStatusId}/{pageNumber}/{rowsPerPage}/{searchCondition}")
    Call<OrderListNameModel> allWithSearchOrder(@Path("orderStatusId") int orderStatusId,
                                                @Path("pageNumber") int pageNumber,
                                                @Path("rowsPerPage") int rowsPerPage,
                                                @Path("searchCondition") String searchCondition);

    //all orders without search
    @GET("api/TailorOrder/OrderStatus/{orderStatusId}/{pageNumber}/{rowsPerPage}")
    Call<OrderListNameModel> allOrder(@Path("orderStatusId") int orderStatusId,
                                      @Path("pageNumber") int pageNumber,
                                      @Path("rowsPerPage") int rowsPerPage);

    //getting user information
    @GET("api/AccountManager/userinfo")
    Call<UserInfoModel> userInfo();

    @GET("api/AccountManager/userinfo")
    Call<JsonObject> userInformation();

    //User dashboard profile
    @GET("api/User")
    Call<UserProfileModel> userProfile();

    @PUT("api/User")
    Call<Void> updatingUserProfile(@Body UserProfileModel userProfileModel);

    //User device Id
    @POST("api/UserDevice")
    Call<UserDeviceIdModel> deviceId(@Body UserDeviceIdModel userDeviceIdModel);

    //delete account
    @POST("api/AccountManager/deletecurrentuser")
    Call<ResponseBody> deleteAccount();

    //tranfor account
    @POST("api/AccountManager/transfercurrentuserastailor")
    Call<ResponseBody> trasforAccount();

    //updating tailor location
    @PUT("api/Tailor/location/{latitude}/{longitude}")
    Call<ResponseBody> tailorLocation(@Path("latitude") double longititude,
                                      @Path("longitude") double latitude);
//user search for tailor
    @GET("api/Tailor/{pageNumber}/{rowsPerPage}/{latitude}/{longitude}")
    Call<UserSearchModel> userSearchTailor(@Path("pageNumber") int pageNumber,
                                           @Path("rowsPerPage") int rowsPerPage,
                                           @Path("latitude") double latitude,
                                           @Path("longitude") double longitude
                                           );
//admin
    @PUT("api/SystemAdmin/userinfo")
    Call<ResponseBody> adminReq(@Body AdminModel adminModel);
}


