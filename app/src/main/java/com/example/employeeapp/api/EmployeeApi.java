package com.example.employeeapp.api;

import com.example.employeeapp.model.Employee;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.DELETE;
import retrofit2.http.Path;

public interface EmployeeApi {

    @GET("api/employees")
    Call<List<Employee>> getEmployees();

    @GET("api/employees/{id}")
    Call<Employee> getEmployeeById(@Path("id") Long id);

    @POST("api/employees")
    Call<Employee> createEmployee(@Body Employee employee);

    @PUT("api/employees/{id}")
    Call<Employee> updateEmployee(@Path("id") Long id, @Body Employee employee);

    @DELETE("api/employees/{id}")
    Call<Void> deleteEmployee(@Path("id") Long id);
}
