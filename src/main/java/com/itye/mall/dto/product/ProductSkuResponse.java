package com.itye.mall.dto.product;

import com.itye.mall.entity.ProductSku;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductSkuResponse {
    private Long id;
    private Long productId;
    private String skuCode;
    private String name;
    private String imageUrl;
    private String specJson;
    private BigDecimal salePrice;
    private BigDecimal marketPrice;
    private Integer stock;
    private Integer availableStock;

    public static ProductSkuResponse from(ProductSku sku) {
        int stock = sku.getStock() == null ? 0 : sku.getStock();
        int lockedStock = sku.getLockedStock() == null ? 0 : sku.getLockedStock();
        return ProductSkuResponse.builder()
                .id(sku.getId())
                .productId(sku.getProductId())
                .skuCode(sku.getSkuCode())
                .name(sku.getName())
                .imageUrl(sku.getImageUrl())
                .specJson(sku.getSpecJson())
                .salePrice(sku.getSalePrice())
                .marketPrice(sku.getMarketPrice())
                .stock(stock)
                .availableStock(Math.max(0, stock - lockedStock))
                .build();
    }
}
