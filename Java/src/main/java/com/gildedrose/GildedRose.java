package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {

        for (Item item : items) {
            ItemType itemType = ItemType.from(item.name);
            
            if(itemType == ItemType.Sulfuras) {
                continue;
            }

            switch (itemType) {
                case AgedBrie:
                    item = updateAgedBrie(item);
                    break;
                case BackstagePasses:
                    item = updateBackstagePasses(item);
                    break;
                case Conjured:
                    item = updateConjured(item);
                    break;
                default:
                    item = updateDefaultItem(item);
                    break;
            }

            if (item.quality > 50) {
                item.quality = 50;
            }

            if (item.quality < 0) {
                item.quality = 0;
            }
            
            item.sellIn--;
        }
    }

    private Item updateAgedBrie(Item agedBrie) {
        int incQualityFactor = agedBrie.sellIn > 0 ? 1 : 2;
        agedBrie.quality += incQualityFactor;
        return agedBrie;
    }

    private Item updateConjured(Item conjured) {
        int decQualityFactor = conjured.sellIn > 0 ? 2 : 4;
        conjured.quality -= decQualityFactor;
        return conjured;
    }

    private Item updateDefaultItem(Item item) {
        int decQualityFactor = item.sellIn > 0 ? 1 : 2;
        item.quality -= decQualityFactor;
        return item;
    }

    private Item updateBackstagePasses(Item backstage) {
        if (backstage.sellIn <= 0) {
            backstage.quality = 0;
            return backstage;
        }

        if (backstage.sellIn <= 5) {
            backstage.quality += 3;
            return backstage;
        }

        if (backstage.sellIn <= 10) {
            backstage.quality += 2;
            return backstage;
        }

        backstage.quality += 1;
        return backstage;
    }

}
