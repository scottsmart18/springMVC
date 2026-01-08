package com.davidniu.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.text.SimpleDateFormat;
import java.util.Date;

public class JsonUtils {

    public static String toJson(Object obj) throws JsonProcessingException {
        return JsonUtils.toJson(obj,"yyyy-MM-dd HH:mm:ss");
    }

    public static String toJson(Object obj, String simpleDateFormat) {
        String jsonStr =null;
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            SimpleDateFormat sdf = new SimpleDateFormat(simpleDateFormat);
            mapper.setDateFormat(sdf);
            jsonStr = mapper.writeValueAsString(obj);
        } catch(JsonProcessingException e){
            e.printStackTrace();
        }
        return jsonStr;

    }
}
