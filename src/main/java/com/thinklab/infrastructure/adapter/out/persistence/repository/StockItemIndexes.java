package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;

import java.util.List;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). The unique one is what refuses a repeated SKU when two
 * requests arrive together.
 */
@Singleton
public class StockItemIndexes implements DeclaredIndexes {

    static final String SKU = "organisationId_1_sku_1";

    @Override
    public String collection() {
        return StockItemMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "sku"), new IndexOptions().name(SKU).unique(true)));
    }
}
