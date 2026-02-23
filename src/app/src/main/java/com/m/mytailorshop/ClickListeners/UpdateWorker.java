package com.m.mytailorshop.ClickListeners;

/**
 * Created by Mubashir a on 8/29/2018.
 */

public interface UpdateWorker {
    public void updateMyWorker(int workerIdentityUserId,String firstName,
                               String lastName,String email,String phoneNumber1,
                               String phoneNumber2,String createdDateTime,
                               int tailorIdentityUserId);
}
