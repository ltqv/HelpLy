package utils;

import javax.servlet.http.HttpServletRequest;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.converters.DateConverter;
import org.apache.commons.beanutils.converters.DateTimeConverter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class XRequest {
    private HttpServletRequest request;
    
    public XRequest(HttpServletRequest request) {
        this.request = request;
    }
    
    public String getParameter(String name, String defaultValue) {
        String value = request.getParameter(name);
        return (value != null && !value.isEmpty()) ? value : defaultValue;
    }
    
    public String getParameter(String name) {
        return getParameter(name, "");
    }
    
    public int getInt(String name, int defaultValue) {
        String value = getParameter(name);
        try {
            return Integer.parseInt(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }
    
    public int getInt(String name) {
        return getInt(name, 0);
    }
    
    public double getDouble(String name, double defaultValue) {
        String value = getParameter(name);
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }
    
    public double getDouble(String name) {
        return getDouble(name, 0.0);
    }
    
    public boolean getBoolean(String name, boolean defaultValue) {
        String value = getParameter(name);
        if (value == null || value.isEmpty()) {
            return defaultValue;
        }
        return Boolean.parseBoolean(value);
    }
    
    public boolean getBoolean(String name) {
        return getBoolean(name, false);
    }
    
    public Date getDate(String name, String pattern) {
        String value = getParameter(name);
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            return sdf.parse(value);
        } catch (Exception e) {
            return null;
        }
    }
    
    public <T> T getBean(Class<T> clazz) {
        try {
            T bean = clazz.newInstance();
            
            // Configure date converter
            DateTimeConverter dtc = new DateConverter(new Date());
            dtc.setPattern("MM/dd/yyyy");
            ConvertUtils.register(dtc, Date.class);
            
            BeanUtils.populate(bean, request.getParameterMap());
            return bean;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}