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
    @DisplayName("Decrease two times of the quality because SellIn less than zero")
    void testDecreaseTwoTimesBecauseSellInNegative() {
        Item[] items = new Item[] { new Item("foo", -1, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(8, app.items[0].quality);
    }

    @Test
    @DisplayName("Aged brie increase one quality on be old")
    void testAgedBrieEvolution() {
        Item[] items = new Item[] { new Item("Aged Brie", 10, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(11, app.items[0].quality);
    }

    @Test
    @DisplayName("Quality is blocked when the item quality is equal 50")
    void testQualityBlockWhenEqual50() {
        Item[] items = new Item[] { new Item("Aged Brie", 10, 50) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].quality);
    }

    @Test
    @DisplayName("Legendary Sulfuras item not increase and not decrease")
    void testLegendaryItemSulfuras() {
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 0, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(10, items[0].quality);
        assertEquals(0, items[0].sellIn);
    }


    @ParameterizedTest
    @DisplayName("Backstage Passes evolution when change parameters")
    @CsvSource({
        "11, 10, 11",
        "4, 10, 13",
        "-1, 10, 0",
        "10, 10, 12",   
        "6, 10, 12",   
        "5, 10, 13",    
        "0, 10, 0",    
        "5, 49, 50"     

    })
    void testBackstagePassesEvolution(int sellIn, int quality, int expectedQuality) {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", sellIn, quality) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(expectedQuality, app.items[0].quality);
    }

    @ParameterizedTest
    @CsvSource({
        "foo, 5, 10, 4, 9",
        "foo, 0, 10, -1, 8",
        "Aged Brie, 0, 10, -1, 12",
    })
    void testSellInEQuality(String name, int sellIn, int quality, int expectedSellIn, int expectedQuality) {
        Item item = new Item(name, sellIn, quality);
        new GildedRose(new Item[] { item }).updateQuality();
        assertEquals(expectedSellIn, item.sellIn);
        assertEquals(expectedQuality, item.quality);
    }
   
    @ParameterizedTest
    @DisplayName("Conjured passes two times of quality")
    @CsvSource({
        "10, 10 , 8",
        "-1, 10, 6"
    })
    void testConjurasEnvolve(int sellIn, int quality,int expectedQuality) {
        Item[] items = new Item[] { new Item("Conjured Mana Cake", sellIn, quality) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(expectedQuality, items[0].quality);
    }
}
