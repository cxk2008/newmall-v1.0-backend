package com.itye.mall.service;

import com.itye.mall.entity.InventoryLog;
import com.itye.mall.entity.ProductSku;
import com.itye.mall.mapper.InventoryLogMapper;
import com.itye.mall.mapper.ProductSkuMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class InventoryService {
    private final ProductSkuMapper productSkuMapper;
    private final InventoryLogMapper inventoryLogMapper;

    public InventoryService(ProductSkuMapper productSkuMapper, InventoryLogMapper inventoryLogMapper) {
        this.productSkuMapper = productSkuMapper;
        this.inventoryLogMapper = inventoryLogMapper;
    }

    public void lockStock(Long skuId, Integer quantity, String bizType, String bizId) {
        int updated = productSkuMapper.lockStock(skuId, quantity);
        if (updated != 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "商品库存不足");
        }
        writeLog(skuId, 3, quantity, bizType, bizId, "订单锁定库存");
    }

    public void unlockStock(Long skuId, Integer quantity, String bizType, String bizId) {
        int updated = productSkuMapper.unlockStock(skuId, quantity);
        if (updated != 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "释放库存失败");
        }
        writeLog(skuId, 4, -quantity, bizType, bizId, "订单释放锁定库存");
    }

    public void deductLockedStock(Long skuId, Integer quantity, String bizType, String bizId) {
        int updated = productSkuMapper.deductLockedStock(skuId, quantity);
        if (updated != 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "扣减库存失败");
        }
        writeLog(skuId, 5, -quantity, bizType, bizId, "支付成功扣减库存");
    }

    private void writeLog(Long skuId, Integer changeType, Integer quantityChange, String bizType, String bizId, String note) {
        ProductSku sku = productSkuMapper.selectById(skuId);
        inventoryLogMapper.insert(InventoryLog.builder()
                .skuId(skuId)
                .changeType(changeType)
                .quantityChange(quantityChange)
                .stockAfter(sku.getStock())
                .lockedStockAfter(sku.getLockedStock())
                .bizType(bizType)
                .bizId(bizId)
                .note(note)
                .build());
    }
}
