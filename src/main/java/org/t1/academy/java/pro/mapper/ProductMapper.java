package org.t1.academy.java.pro.mapper;

import org.mapstruct.*;
import org.t1.academy.java.pro.dto.ProductDto;
import org.t1.academy.java.pro.model.Product;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductMapper {
    @Mapping(source = "userId", target = "user.id")
    Product toEntity(ProductDto productDto);

    @Mapping(source = "user.id", target = "userId")
    ProductDto toProductDto(Product product);

    void updateProductFromDto(ProductDto dto, @MappingTarget Product product);
}