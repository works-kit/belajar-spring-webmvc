package mohammadnuridin.webmvc.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Controller
public class DateController {

    private final SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");

    @GetMapping(path = "/date")
    public void getDate(@RequestParam(name = "date") Date date, HttpServletResponse response)
            throws IOException {
        response.getWriter().print("Date : " + format.format(date));
    }

    @GetMapping(path = "/return-date")
    @ResponseBody
    public String getDateString(@RequestParam(name = "date") Date date)
            throws IOException {
        return "Date : " + format.format(date);
    }

    @GetMapping(path = "/count")
    public void getCount(@RequestParam(name = "count") Integer count, HttpServletResponse response)
            throws IOException {
        response.getWriter().print("Count : " + count);
    }
}
