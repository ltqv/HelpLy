package utils;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class XFile {
    private Map<String, String> fields = new HashMap<>();
    
    public void parse(HttpServletRequest request, String uploadDir) throws ServletException {
        File dir = new File(request.getServletContext().getRealPath(uploadDir));
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        DiskFileItemFactory factory = new DiskFileItemFactory();
        ServletFileUpload upload = new ServletFileUpload(factory);
        upload.setFileSizeMax(1024 * 1024 * 10); // 10MB
        
        try {
            List<FileItem> items = upload.parseRequest(request);
            for (FileItem item : items) {
                if (item.isFormField()) {
                    fields.put(item.getFieldName(), item.getString("UTF-8"));
                } else if (!item.getName().isEmpty()) {
                    String filename = System.currentTimeMillis() + "_" + item.getName();
                    File file = new File(dir, filename);
                    item.write(file);
                    fields.put(item.getFieldName(), filename);
                }
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
    
    public String getField(String name) {
        return fields.get(name);
    }
    
    public String getField(String name, String defaultValue) {
        String value = fields.get(name);
        return (value != null && !value.isEmpty()) ? value : defaultValue;
    }
}