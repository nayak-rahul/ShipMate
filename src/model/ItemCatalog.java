package machineCode.Flipkart.peer_to_peer_delivery.model;

import java.util.Set;

public class ItemCatalog {

    public static final Set<String> ITEMS = Set.of(
            "DOCUMENT",
            "FOOD",
            "MEDICINE",
            "ELECTRONICS",
            "HOUSEHOLD"
    );

    private ItemCatalog() {}
}
