package com.iprody.crm.inquiry_service.mapper;


import com.iprody.crm.inquiry_service.dto.InquiryDto;
import com.iprody.crm.inquiry_service.dto.InquiryUpdateDto;
import com.iprody.crm.inquiry_service.entity.Inquiry;
import org.mapstruct.*;

/**
 * Mapper interface for converting between Inquiry entity and its DTO representations.
 * Utilizes MapStruct to automate object mapping and supports bidirectional mappings.

 * This mapper provides the following functionality:

 * 1. Converts an Inquiry entity to an InquiryDto.
 * 2. Converts an InquiryDto to an Inquiry entity.
 * 3. Updates an existing Inquiry entity using properties from InquiryUpdateDto, with null values ignored.

 * This interface is annotated with {@code @Mapper} to indicate its purpose as a MapStruct mapper.
 * MapStruct will generate the implementation for this interface at build time, providing seamless
 * mapping capabilities with minimal manual coding overhead.
 */
@Mapper(componentModel = "spring")
public interface InquiryMapper {

    /**
     * Converts an {@code Inquiry} entity to an {@code InquiryDto}.
     *
     * @param inquiry the {@code Inquiry} entity to be converted. Must not be null.
     * @return an {@code InquiryDto} representation of the given {@code Inquiry} entity.
     */
    @Mapping(target = "productRefId", source = "productRefId")
    @Mapping(target = "customerRefId", source = "customerRefId")
    @Mapping(target = "managerRefId", source = "managerRefId")
    @Mapping(target = "source", source = "source")
    @Mapping(target = "comment", source = "comment")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "note", source = "note")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    @Mapping(target = "customer", source = "customer")
    @Mapping(target = "receiptEmail", source = "receiptEmail")
    InquiryDto inquiryToInquiryDto(Inquiry inquiry);

    /**
     * Converts an {@code InquiryDto} into an {@code Inquiry} entity.
     * This method uses the inverse of the mapping configuration defined in the
     * {@code inquiryToInquiryDto} method and automatically handles property mapping.
     *
     * @param dto the {@code InquiryDto} to be converted, which contains the data to populate the
     *            {@code Inquiry} entity. Must not be null.
     * @return an {@code Inquiry} entity populated with the properties from the provided {@code InquiryDto}.
     */
    @InheritInverseConfiguration
    Inquiry inquiryDtoToInquiry(InquiryDto dto);

    /**
     * Updates the properties of an existing Inquiry entity with the values from an InquiryUpdateDto object.
     * Null values in the InquiryUpdateDto are ignored and will not overwrite existing values in the Inquiry entity.
     *
     * @param dto the InquiryUpdateDto object containing the updated values. Must not be null.
     * @param inquiry the Inquiry entity to be updated. Must not be null.
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "guid", ignore = true)
    @Mapping(target = "customerRefId", ignore = true)
    @Mapping(target = "source", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateInquiryFromDto(InquiryUpdateDto dto, @MappingTarget Inquiry inquiry);
}
