package com.example.tareas.dto.response;

public class ApiResponse {

    private boolean success;
    private String mensaje;
    private Object data;

    public ApiResponse() {
    }

    public ApiResponse(boolean success, String mensaje, Object data) {
        this.success = success;
        this.mensaje = mensaje;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}