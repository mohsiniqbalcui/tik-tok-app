package com.cybexo.socialapp.model.common;

public class SpecificCategoryResponse {

    private String status;
    private String message;
    private int response_code;
    private int current_page;
    private int total_pages;
    private SpecificCategoryResponseData data;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getResponse_code() {
        return response_code;
    }

    public void setResponse_code(int response_code) {
        this.response_code = response_code;
    }

    public int getCurrent_page() {
        return current_page;
    }

    public void setCurrent_page(int current_page) {
        this.current_page = current_page;
    }

    public int getTotal_pages() {
        return total_pages;
    }

    public void setTotal_pages(int total_pages) {
        this.total_pages = total_pages;
    }

    public SpecificCategoryResponseData getData() {
        return data;
    }

    public void setData(SpecificCategoryResponseData data) {
        this.data = data;
    }
}
