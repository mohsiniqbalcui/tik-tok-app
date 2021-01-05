package com.cybexo.vidyouapp.model;

import com.cybexo.vidyouapp.model.common.VideoModel;

public class VideoAgainstVideoIDResponse {

        private String status;
        private String message;
        private Integer responseCode;
        private VideoModel data = null;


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

        public Integer getResponseCode() {
            return responseCode;
        }

        public void setResponseCode(Integer responseCode) {
            this.responseCode = responseCode;
        }

        public VideoModel getData() {
            return data;
        }

        public void setData(VideoModel data) {
            this.data = data;
        }

}