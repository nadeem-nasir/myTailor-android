package com.m.mytailorshop.Profile;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.Spinner;

import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.Rest.RetrofitClient;
import com.m.mytailorshop.SignUp.CountryListMod;
import com.m.mytailorshop.SignUp.Results;
import com.m.mytailorshop.SignUp.SpinnerPojo;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ProfileFrag extends Fragment implements AdapterView.OnItemSelectedListener, View.OnClickListener {
    EditText mphoneTwo, mphoneThree, mbusinessName, mbusinessAddress, mbussinessPostCode,
            mfacebookAddress, mwebsiteAddress, mbusinessDesp, maboutUs, mLocation;
    String phoneTwo, phoneThree, bussinessName, businessAddress, businessPostCode,
            facebookAddress, websiteAddress, businessDesp, aboutUs, location;
    RadioButton mtravellingYes, mtravellingNo, mhomeAppiointYes, mhomeAppointmentNo,
            mmaleYes, mmaleNo, mfemaleyes, mFemaleNo, mchildernYes, mchildrenNo, msexMale, mSexFemale;
    Spinner mSpinner;
    Boolean traveling, homeAppointment, male, female, children, sex;
    ArrayList<Integer> countryId = new ArrayList<>();
    ArrayList<String> countryName = new ArrayList<>();
    APIService mApiService;
    List<Results> results;
    int singleCountryId, userTypeId;
    Button mProfileSave;
    ProgressBar mProgressbar;
    ProfileModel profile = new ProfileModel();
    List<SpinnerPojo> countryNameList = new ArrayList<>();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        mProgressbar = (ProgressBar) view.findViewById(R.id.profile_progressbar);
        mphoneTwo = (EditText) view.findViewById(R.id.et_profile_phone_2);
        mphoneThree = (EditText) view.findViewById(R.id.et_profile_phone_3);
        mbusinessName = (EditText) view.findViewById(R.id.et_profile_business_name);
        mbusinessAddress = (EditText) view.findViewById(R.id.et_profile_bussiness_address);
        mbussinessPostCode = (EditText) view.findViewById(R.id.et_profile_post_code);
        mfacebookAddress = (EditText) view.findViewById(R.id.et_profile_fb);
        mwebsiteAddress = (EditText) view.findViewById(R.id.et_profile_webiste);
        mbusinessDesp = (EditText) view.findViewById(R.id.et_profile_desp);
        maboutUs = (EditText) view.findViewById(R.id.et_profile_about_us);
        mLocation = (EditText) view.findViewById(R.id.et_profile_location);
        mSpinner = (Spinner) view.findViewById(R.id.sp_profile_location);
        mSpinner.setOnItemSelectedListener(this);
        mProfileSave = (Button) view.findViewById(R.id.btn_profile_save);
        mProfileSave.setOnClickListener(this);
        mtravellingYes = (RadioButton) view.findViewById(R.id.rb_travelling_yes);
        mtravellingNo = (RadioButton) view.findViewById(R.id.rb_travelling_no);
        mhomeAppiointYes = (RadioButton) view.findViewById(R.id.rb_appointment_yes);
        mhomeAppointmentNo = (RadioButton) view.findViewById(R.id.rb_appointmetn_no);
        mmaleYes = (RadioButton) view.findViewById(R.id.male_yes);
        mmaleNo = (RadioButton) view.findViewById(R.id.rb_male_no);
        mfemaleyes = (RadioButton) view.findViewById(R.id.rb_female_yes);
        mFemaleNo = (RadioButton) view.findViewById(R.id.rb_female_no);
        mchildernYes = (RadioButton) view.findViewById(R.id.rb_childern_yes);
        mchildrenNo = (RadioButton) view.findViewById(R.id.rb_childern_no);
        msexMale = (RadioButton) view.findViewById(R.id.rb_sex_male);
        mSexFemale = (RadioButton) view.findViewById(R.id.rb_sex_femal);
        makeCountryRequest();
        makeProfileInformation();
        return view;
    }

    public void validaton() {
        phoneTwo = mphoneTwo.getText().toString().trim();
        phoneThree = mphoneThree.getText().toString().trim();
        bussinessName = mbusinessName.getText().toString().trim();
        businessAddress = mbusinessAddress.getText().toString().trim();
        businessPostCode = mbussinessPostCode.getText().toString().trim();
        facebookAddress = mfacebookAddress.getText().toString().trim();
        websiteAddress = mwebsiteAddress.getText().toString().trim();
        businessDesp = mbusinessDesp.getText().toString().trim();
        aboutUs = maboutUs.getText().toString().trim();
        location = mLocation.getText().toString().trim();
//        if (phoneTwo.length() == 0) {
//            mphoneTwo.setError(GlobalVariable.error_validation);
//        } else if (phoneThree.length() == 0) {
//            mphoneThree.setError(GlobalVariable.error_validation);
//        } else if (bussinessName.length() == 0) {
//            mbusinessName.setError(GlobalVariable.error_validation);
//        } else if (businessAddress.length() == 0) {
//            mbusinessAddress.setError(GlobalVariable.error_validation);
//        } else if (businessPostCode.length() == 0) {
//            mbussinessPostCode.setError(GlobalVariable.error_validation);
//        } else if (facebookAddress.length() == 0) {
//            mfacebookAddress.setError(GlobalVariable.error_validation);
//        } else if (websiteAddress.length() == 0) {
//            mwebsiteAddress.setError(GlobalVariable.error_validation);
//        } else if (businessDesp.length() == 0) {
//            mbusinessDesp.setError(GlobalVariable.error_validation);
//        } else if (aboutUs.length() == 0) {
//            maboutUs.setError(GlobalVariable.error_validation);

//        } else if (location.length() == 0) {
//            mLocation.setError(GlobalVariable.error_validation);
//        } else {
        radioButtonOne();
        radioButtonTwo();
        radioButtonThree();
        radioButtonFour();
        radioButtonFive();
        radioButtonSix();
//        makeProfileUpdateRequest();
//        }

    }

    public void radioButtonOne() {
        if (mtravellingYes.isChecked()) {
            traveling = true;
            Log.e("one", "" + traveling);
        } else {
            traveling = false;
            Log.e("one", "" + traveling);
        }
    }

    public void radioButtonTwo() {
        if (mhomeAppiointYes.isChecked()) {
            homeAppointment = true;
            Log.e("two", "" + homeAppointment);

        } else {
            homeAppointment = false;
            Log.e("two", "" + homeAppointment);
        }
    }

    public void radioButtonThree() {
        if (mmaleYes.isChecked()) {
            male = true;
            Log.e("three", "" + male);
        } else {
            male = false;
            Log.e("three", "" + male);
        }
    }

    public void radioButtonFour() {
        if (mfemaleyes.isChecked()) {
            female = true;
            Log.e("four", "" + female);

        } else {
            female = false;
            Log.e("four", "" + female);
        }
    }

    public void radioButtonFive() {
        if (mchildernYes.isChecked()) {
            children = true;
            Log.e("five", "" + children);

        } else {
            children = false;
            Log.e("five", "" + children);
        }
    }

    public void radioButtonSix() {
        if (msexMale.isChecked()) {
            sex = true;
            Log.e("six", "" + sex);
        } else {
            sex = false;
            Log.e("six", "" + sex);
        }
    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
        singleCountryId = spinnerPojo.getId();
        String myCityName = spinnerPojo.getCountryname();
        mLocation.setText(myCityName);

//        singleCountryId = results.get(position).getCountryId();
//        String countryNames = results.get(position).getName();
//        mLocation.setText(countryNames);
        Log.e("id", "" + singleCountryId);


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public void makeCountryRequest() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<CountryListMod> countryList = mApiService.getCountryList(1, 200);
        countryList.enqueue(new Callback<CountryListMod>() {
            @Override
            public void onResponse(Call<CountryListMod> call, Response<CountryListMod> response) {
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    results = response.body().getResults();

                    for (int i = 0; i < results.size(); i++) {
//                        countryNameList.add(new SpinnerPojo(response.body().getResults().get(i).getCountryId(),
//                                ((response.body().getResults().get(i).getName().toString()))));


                        int id = results.get(i).getCountryId();
                        String countriesName = results.get(i).getName();

                        countryNameList.add(new SpinnerPojo(id, countriesName));
//                        countryId.add(id);
//                        countryName.add(countriesName);
                    }
                    setAdapter(countryNameList);
                    if (response.body().getResults().size() == 0) {
                        Toasts.notFound(getContext());
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(getContext());
                            break;
                        case 204:
                            Toasts.notFound(getContext());
                            break;
                        case 401:
                            Toasts.unAuthorized(getContext());
                            Intent gotoLogin = new Intent(getActivity(), UserLogin.class);
                            startActivity(gotoLogin);
                            getActivity().finish();
                            break;
                        case 500:
                            Toasts.serverError(getContext());
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }

            }

            @Override
            public void onFailure(Call<CountryListMod> call, Throwable t) {
                Log.e("failure", "" + t.toString());
                Toasts.failureToast(getContext());
            }
        });


    }

    public void setAdapter(List<SpinnerPojo> countryList) {
        ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<>(getContext(),
                R.layout.spinner_layout, countryList);
//        adp1.setDropDownViewResource(android.R.layout.simple_list_item_1);
        mSpinner.setAdapter(adp1);
        for (int i = 0; i < countryId.size(); i++) {
            countryId.get(i).equals(singleCountryId);
            mSpinner.setSelection(i, true);
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_profile_save:
                validaton();
                break;
        }
    }

    public void makeProfileUpdateRequest() {
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        ProfileModel profileModel = new ProfileModel();
        profileModel.setIdentityUserId(userTypeId);
        profileModel.setBusinessPhoneNumber2(phoneTwo);
        profileModel.setBusinessPhoneNumber3(phoneThree);
        profileModel.setBusinessName(bussinessName);
        profileModel.setBusinessStreetAddress(businessAddress);
        profileModel.setBusinessPostCode(businessPostCode);
        profileModel.setBusinessFacebookPage(facebookAddress);
        profileModel.setBusinessWebsite(websiteAddress);
        profileModel.setBusinessDescriptions(businessDesp);
        profileModel.setBusinessAboutUsText(aboutUs);
//        profileModel.setLocation(location);
        profileModel.setCountryId(singleCountryId);
        profileModel.setTravelingTailor(traveling);
        profileModel.setHomeAppointment(homeAppointment);
        profileModel.setMaleGarments(male);
        profileModel.setFemaleGarments(female);
        profileModel.setChildGarments(children);
        profileModel.setTailorSex(sex);


        Call<Void> makeProfile = mApiService.updateProfile(profileModel);
        makeProfile.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 200) {
                    Toasts.updateToast(getContext());
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(getContext());
                            break;
                        case 204:
                            Toasts.notFound(getContext());
                            break;
                        case 401:
                            Toasts.unAuthorized(getContext());
                            Intent gotoLogin = new Intent(getActivity(), UserLogin.class);
                            startActivity(gotoLogin);
                            getActivity().finish();
                            break;
                        case 500:
                            Toasts.serverError(getContext());
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
                Log.e("success", "" + response.code());
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mProgressbar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
                Log.e("success", "" + t.toString());
            }
        });


    }

    public void makeProfileInformation() {
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<ProfileModel> profileInfo = mApiService.profileInfo();
        profileInfo.enqueue(new Callback<ProfileModel>() {
            @Override
            public void onResponse(Call<ProfileModel> call, Response<ProfileModel> response) {
                Log.e("infosuccess", "" + response.code());
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    profile = response.body();
                    userTypeId = response.body().getIdentityUserId();
                    phoneTwo = response.body().getBusinessPhoneNumber2();
                    phoneThree = response.body().getBusinessPhoneNumber3();
                    bussinessName = response.body().getBusinessName();
                    businessAddress = response.body().getBusinessStreetAddress();
                    businessPostCode = response.body().getBusinessPostCode();
                    facebookAddress = response.body().getBusinessFacebookPage();
                    websiteAddress = response.body().getBusinessWebsite();
                    businessDesp = response.body().getBusinessDescriptions();
                    aboutUs = response.body().getBusinessAboutUsText();
                    location = response.body().getLocation();
                    traveling = response.body().getTravelingTailor();
                    homeAppointment = response.body().getHomeAppointment();
                    male = response.body().getMaleGarments();
                    female = response.body().getFemaleGarments();
                    children = response.body().getChildGarments();
                    sex = response.body().getTailorSex();
                    if (traveling != null) {
                        if (traveling == true) {
                            mtravellingYes.setChecked(true);
                        } else {
                            mtravellingNo.setChecked(true);

                        }
                    }
                    if (homeAppointment != null) {
                        if (homeAppointment == true) {
                            mhomeAppiointYes.setChecked(true);
                        } else {
                            mhomeAppointmentNo.setChecked(true);

                        }
                    }
                    if (male != null) {
                        if (male == true) {
                            mmaleYes.setChecked(true);
                        } else {
                            mmaleNo.setChecked(true);
                        }
                    }
                    if (female != null) {
                        if (female == true) {
                            mfemaleyes.setChecked(true);
                        } else {
                            mFemaleNo.setChecked(true);
                        }
                    }
                    if (children != null) {
                        if (children == true) {
                            mchildernYes.setChecked(true);
                        } else {
                            mchildrenNo.setChecked(true);
                        }
                    }
                    if (sex != null) {
                        if (sex == true) {
                            msexMale.setChecked(true
                            );
                        } else {
                            mSexFemale.setChecked(true);
                        }
                    }
                    if (phoneTwo != null) {
                        mphoneTwo.setText(phoneTwo);
                    }
                    if (phoneThree != null) {
                        mphoneThree.setText(phoneThree);
                    }
                    if (bussinessName != null) {
                        mbusinessName.setText(bussinessName);
                    }
                    if (businessAddress != null) {
                        mbusinessAddress.setText(businessAddress);
                    }
                    if (businessPostCode != null) {
                        mbussinessPostCode.setText(businessPostCode);
                    }
                    if (facebookAddress != null) {
                        mfacebookAddress.setText(facebookAddress);
                    }
                    if (websiteAddress != null) {
                        mwebsiteAddress.setText(websiteAddress);
                    }
                    if (businessDesp != null) {
                        mbusinessDesp.setText(businessDesp);
                    }
                    if (aboutUs != null) {
                        maboutUs.setText(aboutUs);
                    }
                    if (location != null) {
                        mLocation.setText(location);
                    }

                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(getContext());
                            break;
                        case 400:
                            Toasts.toast(getContext(), "Bad request");
                            break;
                        case 204:
                            Toasts.notFound(getContext());
                            break;
                        case 401:
                            Toasts.unAuthorized(getContext());
                            Intent gotoLogin = new Intent(getActivity(), UserLogin.class);
                            startActivity(gotoLogin);
                            getActivity().finish();
                            break;
                        case 500:
                            Toasts.serverError(getContext());
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<ProfileModel> call, Throwable t) {
                Log.e("fail", "" + t.toString());
                mProgressbar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });

    }
}
