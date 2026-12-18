package org.formation.controller;


import org.formation.dto.CoffeeDto;
import org.formation.entity.Coffee;
import org.formation.service.CoffeeService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(CoffeeController.class)
public class CoffeeControllerTest {
    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private CoffeeService coffeeService;

//    @MockitoBean
//    JwtDecoder jwt;

    @Test
    void getCoffeeByIdShouldReturn404() throws Exception {
        /// Given
        given(coffeeService.getCoffee(99L)).willReturn(Optional.empty());

        /// When
        mvc.perform(
                        get("/coffees/99")//.with(jwt())
                )
                /// Then
                .andExpect(status().isNotFound());

    }

    @Test
    void createCoffeeWithInvalidBodyShouldReturn400() throws Exception {

        mvc.perform(
                        post("/coffees")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(
                                        """
                                                {
                                                    "price": -1
                                                }
                                                """
                                )

                )
                .andDo(print())
                .andExpect(jsonPath("$.price").value("price should be over 0"))
                .andExpect(jsonPath("$.name").value("Coffee name cannot be null"))
                .andExpect(status().isBadRequest());

    }

    @Test
    void getPagedCoffeesShouldReturnPaginatedResult() throws Exception {
        /// Given
        List<CoffeeDto> coffees = List.of(
                new CoffeeDto(1L, "Espresso", 87),
                new CoffeeDto(2L, "Latte", 76),
                new CoffeeDto(3L, "Coffee", 78)
        );

        Page<CoffeeDto> page = new PageImpl<>(coffees, PageRequest.of(0, 5), 3);

        given(coffeeService.allCoffees(any(Pageable.class))).willReturn(page);

        /// When
        mvc.perform(
                get("/coffees/paged")
                        .param("page", "0")
                        .param("size", "5")
        ).andDo(print())
                /// Then
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(3))
                .andExpect(jsonPath("$.content[0].name").value("Espresso"))
                .andExpect(jsonPath("$.content[0].price").value(87))
                .andExpect(jsonPath("$.totalPages").value(1));


        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        then(coffeeService).should().allCoffees(captor.capture());

        assertThat(captor.getValue().getPageNumber()).isZero();
        assertThat(captor.getValue().getPageSize()).isEqualTo(5);



    }

}
