package com.gildedrose;

public enum ItemType {
    AgedBrie,
    Sulfuras,
    BackstagePasses,
    Conjured,
    None;

    static ItemType from(String name) {
        switch (name) {
            case "Aged Brie":
                return ItemType.AgedBrie;
            case "Backstage passes to a TAFKAL80ETC concert":
                return ItemType.BackstagePasses;
            case "Sulfuras, Hand of Ragnaros":
                return ItemType.Sulfuras;
            case "Conjured Mana Cake":
                return ItemType.Conjured;
            default:
                return ItemType.None;
        }
    }
}
