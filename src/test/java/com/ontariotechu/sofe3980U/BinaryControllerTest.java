package com.ontariotechu.sofe3980U;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@WebMvcTest(BinaryController.class)
public class BinaryControllerTest {

    @Autowired
    private MockMvc mvc;

    // ✅ Default load
    @Test
    public void getDefault() throws Exception {
        this.mvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"))
            .andExpect(model().attribute("operand1", ""))
            .andExpect(model().attribute("operand1Focused", false));
    }

    // ✅ With parameter
    @Test
    public void getParameter() throws Exception {
        this.mvc.perform(get("/").param("operand1","111"))
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"))
            .andExpect(model().attribute("operand1", "111"))
            .andExpect(model().attribute("operand1Focused", true));
    }

    // ✅ Valid addition
    @Test
    public void postParameter() throws Exception {
        this.mvc.perform(post("/")
                .param("operand1","111")
                .param("operator","+")
                .param("operand2","111"))
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
            .andExpect(model().attribute("result", "1110"))
            .andExpect(model().attribute("operand1", "111"));
    }

    // ⭐ Edge case — invalid binary becomes 0
    @Test
    public void postInvalidBinary() throws Exception {
        this.mvc.perform(post("/")
                .param("operand1","ABC")
                .param("operator","+")
                .param("operand2","1"))
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
            .andExpect(model().attribute("result", "1"));
    }

    // ⭐ Required test — page loads
    @Test
    public void testCalculatorLoads() throws Exception {
        this.mvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"));
    }

    // ⭐ Required test — invalid operator
    @Test
    public void testInvalidOperatorShowsError() throws Exception {
        this.mvc.perform(post("/")
                .param("operand1", "10")
                .param("operand2", "1")
                .param("operator", "%"))
            .andExpect(status().isOk())
            .andExpect(view().name("error"));
    }
}
