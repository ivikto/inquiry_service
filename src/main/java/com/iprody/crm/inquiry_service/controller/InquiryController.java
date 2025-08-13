package com.iprody.crm.inquiry_service.controller;

import com.iprody.crm.inquiry_service.dto.InquiryCreateDto;
import com.iprody.crm.inquiry_service.dto.InquiryDto;
import com.iprody.crm.inquiry_service.dto.InquiryUpdateDto;
import com.iprody.crm.inquiry_service.exception.BadRequestException;
import com.iprody.crm.inquiry_service.service.InquiryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

import static com.iprody.crm.inquiry_service.util.ParseSortString.parseSort;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@Validated
@Tag(name = "Inquiry", description = "API для управления запросами (Inquiry)")
public class InquiryController {

    private final InquiryService inquiryService;

    /**
     * Создание нового Inquiry.
     */
    @Operation(
            summary = "Создать новый запрос (Inquiry)",
            description = "Создает новый запрос на основе данных, переданных в `InquiryCreateDto`.",
            responses = {
                @ApiResponse(responseCode = "201", description = "Успешное создание запроса",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = InquiryDto.class))),
                @ApiResponse(responseCode = "400", description = "Неверный запрос", content = @Content)
            }
    )
    @PostMapping("/create")
    public Mono<InquiryDto> create(@Valid @RequestBody InquiryCreateDto dto) {
        return inquiryService.createInquiry(dto);
    }

    /**
     * Обновление существующего Inquiry.
     */
    @Operation(
            summary = "Обновить запрос (Inquiry)",
            description = "Обновляет существующий запрос на основе идентификатора и данных в `InquiryUpdateDto`.",
            responses = {
                @ApiResponse(responseCode = "200", description = "Успешное обновление запроса", 
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = InquiryDto.class))),
                @ApiResponse(responseCode = "404", description = "Запрос не найден", content = @Content)
            }
    )
    @PatchMapping("/update/{guid}")
    public Mono<InquiryDto> update(
            @PathVariable("guid") @Parameter(description = "Уникальный идентификатор запроса") UUID guid,
            @Valid @RequestBody InquiryUpdateDto dto) {
        if(dto.isEmpty()) {
            throw new BadRequestException("Bad request");
        }
        return inquiryService.updateInquiry(guid, dto);
    }

    /**
     * Поиск Inquiry по GUID.
     */
    @Operation(
            summary = "Найти запрос по GUID",
            description = "Возвращает запрос по его уникальному идентификатору.",
            responses = {
                @ApiResponse(responseCode = "200", description = "Успешный результат", 
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = InquiryDto.class))),
                @ApiResponse(responseCode = "404", description = "Запрос не найден", content = @Content)
            }
    )
    @GetMapping("/search/{guid}")
    public Mono<InquiryDto> getInquiryByGuid(@PathVariable("guid") UUID guid) {
        return inquiryService.getInquiryByGuid(guid);
    }

    /**
     * Поиск Inquiry по критериям.
     */
    @Operation(
            summary = "Найти запросы по критериям",
            description = "Возвращает список запросов, соответствующих переданным критериям. Возможно также использовать пагинацию и сортировку.",
            responses = {
                @ApiResponse(responseCode = "200", description = "Успешный результат", 
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = InquiryDto.class)))
            }
    )
    @GetMapping("/search/")
    public Flux<InquiryDto> searchInquiryByCriteria(
            @RequestParam(defaultValue = "0") @Parameter(description = "Номер страницы (по умолчанию 0)")  int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Размер страницы (по умолчанию 10)") int size,
            @RequestParam(required = false) @Parameter(description = "Идентификатор клиента") UUID customerRefId,
            @RequestParam(required = false) @Parameter(description = "Идентификатор менеджера") UUID managerRefId,
            @RequestParam(required = false) @Parameter(description = "Идентификатор продукта") UUID productRefId,
            @RequestParam(required = false) @Parameter(description = "Статус запроса (NEW, IN_PROGRESS, PAYMENT, PAID, REJECTED)")
            @Pattern(regexp = "NEW|IN_PROGRESS|PAYMENT|PAID|REJECTED", message = "Не верное значения статуса") String status,
            @RequestParam(required = false, defaultValue = "created_at,desc") 
            @Parameter(description = "Сортировка (формат: поле,порядок, created_at, status)")
            @Pattern(regexp = "created_at,asc|created_at,desc|status,asc|status,desc", message = "Не верный формат для сортировки: field,asc|desc - fields: created_at, status") String sort) {

        Pageable pageable = PageRequest.of(page, size, parseSort(sort));
        return inquiryService.searchInquiry(pageable, customerRefId, managerRefId, productRefId, status);
    }


}