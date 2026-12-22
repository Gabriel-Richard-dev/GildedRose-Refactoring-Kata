package com.gildedrose;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.DisplayName;

class GildedRoseTest {

    @Test
    @DisplayName("Quality of item cannot be negative")
    void testCannotNegative() {
        Item[] items = new Item[] { new Item("foo", 0, 1) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertFalse(app.items[0].quality < 0);
    }

    @Test
    @DisplayName("Decrese two times of the quality because SellIn minnor than zero")
    void testDecreseTwoTimesBecauseSellInNegative() {
        Item[] items = new Item[] { new Item("foo", -1, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(app.items[0].quality, 8);
    }

    @Test
    @DisplayName("Aged brie increase one quality on be old")
    void testAgedBrieEvolution() {
        Item[] items = new Item[] { new Item("Aged Brie", 10, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(app.items[0].quality, 11);
    }

    @Test
    @DisplayName("Quality is blocked when the item quality is equal 50")
    void testQualityBlockWhenEqual50() {
        Item[] items = new Item[] { new Item("Aged Brie", 10, 50) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(items[0].quality, 50);
    }

    @Test
    @DisplayName("Legendary Sulfuras item not increase and not decrease")
    void testLegendaryItemSulfuras() {
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 0, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(items[0].quality, 10);
        assertEquals(items[0].sellIn,0);
    }


    @ParameterizedTest
    @DisplayName("Backstage Passes evolution when change paramethers")
    @CsvSource({
        "11, 10, 11",
        "4, 10, 13",
        "-1, 10, 0"
    })
    void testBackstagePassesEvolution(int sellIn, int quality, int expectedQuality) {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", sellIn, quality) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(app.items[0].quality, expectedQuality);
    }
}
