package vn.edu.sof3022.workshop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class WebPageTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void trangChuHienThiCauHinhVaDanhSachWorkshop() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Workshop Hub")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Học kỳ 1")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Spring Boot căn bản")));
    }

    @Test
    void trangWorkshopVaChiTietHoatDong() throws Exception {
        mockMvc.perform(get("/workshops"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Danh sách workshop")));

        mockMvc.perform(get("/workshops/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Phiếu đăng ký")));
    }

    @Test
    void trangKiemTraScopeHienThiBaBean() throws Exception {
        mockMvc.perform(get("/scope"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Singleton")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Request")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Session")));
    }

    @Test
    void trangCauHinhThongBaoHienThiBaKenh() throws Exception {
        mockMvc.perform(get("/settings/notifications"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Email")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("SMS")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Website notification")));
    }

    @Test
    void workshopKhongTonTaiTraVe404() throws Exception {
        mockMvc.perform(get("/workshops/9999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Không tìm thấy workshop")));
    }
}
