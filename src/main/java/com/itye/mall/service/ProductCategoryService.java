package com.itye.mall.service;

import com.itye.mall.dto.product.CategoryTreeNode;
import com.itye.mall.entity.ProductCategory;
import com.itye.mall.mapper.ProductCategoryMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductCategoryService {
    private final ProductCategoryMapper productCategoryMapper;

    public ProductCategoryService(ProductCategoryMapper productCategoryMapper) {
        this.productCategoryMapper = productCategoryMapper;
    }

    public List<CategoryTreeNode> tree() {
        List<ProductCategory> categories = productCategoryMapper.selectEnabled();
        Map<Long, CategoryTreeNode> nodeMap = new LinkedHashMap<>();
        for (ProductCategory category : categories) {
            nodeMap.put(category.getId(), CategoryTreeNode.builder()
                    .id(category.getId())
                    .parentId(category.getParentId())
                    .name(category.getName())
                    .iconUrl(category.getIconUrl())
                    .bannerUrl(category.getBannerUrl())
                    .sortOrder(category.getSortOrder())
                    .level(category.getLevel())
                    .children(new ArrayList<>())
                    .build());
        }

        List<CategoryTreeNode> roots = new ArrayList<>();
        for (CategoryTreeNode node : nodeMap.values()) {
            if (node.getParentId() == null || !nodeMap.containsKey(node.getParentId())) {
                roots.add(node);
            } else {
                nodeMap.get(node.getParentId()).getChildren().add(node);
            }
        }
        return roots;
    }
}
